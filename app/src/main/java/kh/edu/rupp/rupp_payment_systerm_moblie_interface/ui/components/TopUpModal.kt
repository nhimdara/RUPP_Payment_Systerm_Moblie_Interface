package kh.edu.rupp.rupp_payment_systerm_moblie_interface.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.QrCode2
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kh.edu.rupp.rupp_payment_systerm_moblie_interface.R
import kh.edu.rupp.rupp_payment_systerm_moblie_interface.ui.design.Fmt
import kh.edu.rupp.rupp_payment_systerm_moblie_interface.ui.design.GradientButton
import kh.edu.rupp.rupp_payment_systerm_moblie_interface.ui.design.Rupp
import kh.edu.rupp.rupp_payment_systerm_moblie_interface.ui.feature.pay.QrCode
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class TopUpDepositMethod(
    val title: String,
    val subtitle: String,
    val badge: String,
    val backendCode: String,
    val color: Color,
    val qrHeader: String
) {
    BAKONG("Bakong", "Any Khmer Bank", "KHQR", "KHQR_BAKONG", Color(0xFFD62828), "KHQR Individual"),
    ABA("ABA Pay", "Instant Push", "ABA", "ABA_PAYWAY", Color(0xFF096894), "ABA Pay QR"),
    WING("Wing Bank", "Wallet / App", "WING", "WING", Color(0xFF059669), "Wing Bank QR")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopUpModal(
    currentBalance: Double = 145.00,
    isSubmitting: Boolean = false,
    onDismiss: () -> Unit,
    onTopUpConfirmed: (amount: Double, methodCode: String, reference: String) -> Unit,
    sheetState: SheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
) {
    var selectedAmount by remember { mutableDoubleStateOf(20.0) }
    var customAmountText by remember { mutableStateOf("") }
    var selectedMethod by remember { mutableStateOf(TopUpDepositMethod.BAKONG) }
    var secondsLeft by remember { mutableIntStateOf(15 * 60) }

    val clipboard = LocalClipboardManager.current
    val presetAmounts = listOf(10.0, 20.0, 50.0, 100.0, 200.0)
    val dateStamp = remember { SimpleDateFormat("yyyyMMdd", Locale.US).format(Date()) }
    val randomSuffix = remember { (1000..9999).random() }
    val reference = remember(selectedMethod) {
        "${selectedMethod.badge}-$dateStamp-TOPUP$randomSuffix"
    }

    LaunchedEffect(selectedMethod, selectedAmount) {
        secondsLeft = 15 * 60
        while (secondsLeft > 0) {
            delay(1000L)
            secondsLeft--
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.background,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
        ) {
            // Header Row (matching PayScreen)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(Color.White)
                            .border(1.dp, Rupp.colors.cardBorder, CircleShape)
                            .padding(4.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.rupp_logo),
                            contentDescription = "RUPP Seal",
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    Column {
                        Text(
                            text = "Top Up Student Balance",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Current wallet: ${Fmt.usd(currentBalance)} USD",
                            style = MaterialTheme.typography.bodySmall,
                            color = Rupp.colors.muted
                        )
                    }
                }

                IconButton(onClick = onDismiss) {
                    Icon(Icons.Default.Close, contentDescription = "Close")
                }
            }

            Spacer(Modifier.height(10.dp))
            Box(Modifier.fillMaxWidth().height(1.dp).background(Rupp.colors.cardBorder))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // AMOUNT (USD)
                Text(
                    "AMOUNT (USD)",
                    style = MaterialTheme.typography.labelMedium,
                    color = Rupp.colors.muted,
                    fontWeight = FontWeight.Bold
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    presetAmounts.forEach { amt ->
                        val active = customAmountText.isBlank() && selectedAmount == amt
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    if (active) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.surface
                                )
                                .border(
                                    1.dp,
                                    if (active) MaterialTheme.colorScheme.primary else Rupp.colors.cardBorder,
                                    RoundedCornerShape(12.dp)
                                )
                                .clickable {
                                    customAmountText = ""
                                    selectedAmount = amt
                                }
                                .padding(vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "$${amt.toInt()}",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = if (active) Color.White else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = customAmountText,
                    onValueChange = { input ->
                        val filtered = input.filter { it.isDigit() || it == '.' }
                        customAmountText = filtered
                        filtered.toDoubleOrNull()?.let { if (it > 0) selectedAmount = it }
                    },
                    label = { Text("Custom amount (USD)") },
                    prefix = { Text("$") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                // PAYMENT METHOD (matching PayScreen tiles)
                Text(
                    "PAYMENT METHOD",
                    style = MaterialTheme.typography.labelMedium,
                    color = Rupp.colors.muted,
                    fontWeight = FontWeight.Bold
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    TopUpDepositMethod.entries.forEach { method ->
                        val active = selectedMethod == method
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(16.dp))
                                .background(
                                    if (active) method.color.copy(alpha = 0.06f)
                                    else MaterialTheme.colorScheme.surface
                                )
                                .border(
                                    width = if (active) 1.8.dp else 1.dp,
                                    color = if (active) method.color else Rupp.colors.cardBorder,
                                    shape = RoundedCornerShape(16.dp)
                                )
                                .clickable { selectedMethod = method }
                                .padding(vertical = 12.dp, horizontal = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(method.color)
                                    .padding(horizontal = 10.dp, vertical = 5.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = method.badge,
                                    color = Color.White,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                            Text(
                                text = method.title,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1
                            )
                            Text(
                                text = method.subtitle,
                                style = MaterialTheme.typography.labelSmall,
                                color = Rupp.colors.muted,
                                maxLines = 1
                            )
                        }
                    }
                }

                // KHQR / Bank QR Panel (matching PayScreen exactly)
                Column(
                    Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(MaterialTheme.colorScheme.surface)
                        .border(1.dp, Rupp.colors.cardBorder, RoundedCornerShape(20.dp))
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Rounded.QrCode2,
                            null,
                            tint = selectedMethod.color,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            selectedMethod.qrHeader,
                            color = selectedMethod.color,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            "RUPP Finance Acct",
                            style = MaterialTheme.typography.labelMedium,
                            color = Rupp.colors.muted
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Box(Modifier.fillMaxWidth().height(1.dp).background(Rupp.colors.cardBorder))
                    Spacer(Modifier.height(14.dp))

                    val payload =
                        "RUPP-TOPUP|amount=${"%.2f".format(Locale.US, selectedAmount)}|currency=USD|ref=$reference|method=${selectedMethod.badge}"

                    Box(
                        Modifier
                            .size(196.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .background(Color.White)
                            .border(1.dp, Rupp.colors.cardBorder, RoundedCornerShape(18.dp))
                            .padding(10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        QrCode(payload, Modifier.fillMaxSize())
                        Text(
                            selectedMethod.badge,
                            color = Color.White,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.ExtraBold,
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(selectedMethod.color)
                                .border(2.dp, Color.White, RoundedCornerShape(6.dp))
                                .padding(horizontal = 6.dp, vertical = 4.dp)
                        )
                    }

                    Spacer(Modifier.height(12.dp))
                    Text(
                        "Scan with Bakong or any Cambodian banking app",
                        style = MaterialTheme.typography.bodySmall,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        "Acct. Name: RUPP TREASURY (STUDENT WALLET)",
                        style = MaterialTheme.typography.labelMedium,
                        color = Rupp.colors.muted,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "Amount: ${Fmt.usd(selectedAmount)} USD (${Fmt.khr(selectedAmount)})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(10.dp))
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .clickable { clipboard.setText(AnnotatedString(reference)) }
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text(
                                "Reference (add to transfer note)",
                                style = MaterialTheme.typography.labelSmall,
                                color = Rupp.colors.muted
                            )
                            Text(
                                reference,
                                fontFamily = FontFamily.Monospace,
                                style = MaterialTheme.typography.titleSmall
                            )
                        }
                        Icon(
                            Icons.Rounded.ContentCopy,
                            "Copy reference",
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Rounded.Timer,
                            null,
                            tint = if (secondsLeft < 60) Rupp.colors.danger else Rupp.colors.muted,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            if (secondsLeft > 0) "QR expires in ${Fmt.mmss(secondsLeft.toLong())}"
                            else "QR expired. Close and reopen to refresh.",
                            style = MaterialTheme.typography.labelMedium,
                            color = if (secondsLeft < 60) Rupp.colors.danger else Rupp.colors.muted
                        )
                    }
                }
            }

            Box(Modifier.fillMaxWidth().height(1.dp).background(Rupp.colors.cardBorder))
            Box(Modifier.padding(horizontal = 20.dp, vertical = 16.dp)) {
                GradientButton(
                    text = "Done · Send to Finance (${Fmt.usd(selectedAmount)})",
                    icon = Icons.Rounded.CheckCircle,
                    loading = isSubmitting,
                    enabled = selectedAmount > 0 && secondsLeft > 0 && !isSubmitting,
                    onClick = { onTopUpConfirmed(selectedAmount, selectedMethod.backendCode, reference) }
                )
            }
        }
    }
}
