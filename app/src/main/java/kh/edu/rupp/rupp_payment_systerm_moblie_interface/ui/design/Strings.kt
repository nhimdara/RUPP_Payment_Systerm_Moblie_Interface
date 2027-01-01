package kh.edu.rupp.rupp_payment_systerm_moblie_interface.ui.design

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf

enum class AppLanguage(val code: String, val shortLabel: String, val nativeLabel: String) {
    EN("en", "EN", "English"),
    KH("km", "KH", "ខ្មែរ");

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code.equals(code, ignoreCase = true) } ?: EN
    }
}

@Immutable
data class RuppStrings(
    // Tabs
    val tabHome: String,
    val tabPayments: String,
    val tabHistory: String,
    val tabProfile: String,

    // Profile & Settings
    val myProfile: String,
    val studentAccount: String,
    val account: String,
    val username: String,
    val email: String,
    val studentRecord: String,
    val academicInfo: String,
    val edit: String,
    val faculty: String,
    val department: String,
    val major: String,
    val majorCode: String,
    val academicYear: String,
    val notSet: String,
    val preferences: String,
    val darkMode: String,
    val darkModeSubtitle: String,
    val language: String,
    val languageSubtitle: String,
    val server: String,
    val signOut: String,
    val signOutTitle: String,
    val signOutMessage: String,
    val cancel: String,
    val save: String,
    val saving: String,
    val footerBrand: String,

    // Home / Pay / History / Login
    val homeTuitionTitle: String,
    val homePayNow: String,
    val homeTopUp: String,
    val homeHistory: String,
    val homeRecentPayments: String,
    val homeCampusCards: String,
    val payTitle: String,
    val paySubtitle: String,
    val historyTitle: String,
    val historySubtitle: String,
    val loginSignIn: String,
    val loginSubtitle: String,
    val notificationsTitle: String,
    val markAllRead: String
)

val EnStrings = RuppStrings(
    tabHome = "Home",
    tabPayments = "Payments",
    tabHistory = "History",
    tabProfile = "Profile",

    myProfile = "My Profile",
    studentAccount = "STUDENT ACCOUNT",
    account = "Account",
    username = "Username",
    email = "Email",
    studentRecord = "Student record",
    academicInfo = "Academic Information",
    edit = "Edit",
    faculty = "Faculty",
    department = "Department",
    major = "Major",
    majorCode = "Major code",
    academicYear = "Academic year",
    notSet = "Not set",
    preferences = "Preferences",
    darkMode = "Dark mode",
    darkModeSubtitle = "Navy night theme",
    language = "Language",
    languageSubtitle = "Switch English / ខ្មែរ",
    server = "Server",
    signOut = "Sign out",
    signOutTitle = "Sign out?",
    signOutMessage = "You'll need your username and password to sign in again.",
    cancel = "Cancel",
    save = "Save",
    saving = "Saving…",
    footerBrand = "RUPP Pay · Royal University of Phnom Penh",

    homeTuitionTitle = "Tuition Balance",
    homePayNow = "Pay Now",
    homeTopUp = "Top Up",
    homeHistory = "History",
    homeRecentPayments = "Recent Payments",
    homeCampusCards = "Smart Campus Cards",
    payTitle = "Payments",
    paySubtitle = "TUITION & CAMPUS SERVICES",
    historyTitle = "Payment History",
    historySubtitle = "TUITION & CAMPUS SERVICES",
    loginSignIn = "Sign In",
    loginSubtitle = "Royal University of Phnom Penh",
    notificationsTitle = "Notifications",
    markAllRead = "Mark all read"
)

val KhStrings = RuppStrings(
    tabHome = "ទំព័រដើម",
    tabPayments = "បង់ប្រាក់",
    tabHistory = "ប្រវត្តិ",
    tabProfile = "គណនី",

    myProfile = "គណនីរបស់ខ្ញុំ",
    studentAccount = "គណនីនិស្សិត",
    account = "គណនី",
    username = "ឈ្មោះអ្នកប្រើ",
    email = "អ៊ីមែល",
    studentRecord = "លេខសម្គាល់និស្សិត",
    academicInfo = "ព័ត៌មានសិក្សា",
    edit = "កែសម្រួល",
    faculty = "មហាវិទ្យាល័យ",
    department = "ដេប៉ាតឺម៉ង់",
    major = "ជំនាញ",
    majorCode = "កូដជំនាញ",
    academicYear = "ឆ្នាំសិក្សា",
    notSet = "មិនទាន់កំណត់",
    preferences = "ការកំណត់",
    darkMode = "មុខងារងងឹត",
    darkModeSubtitle = "ផ្ទៃពណ៌ងងឹត",
    language = "ភាសា",
    languageSubtitle = "ប្តូរភាសា English / ខ្មែរ",
    server = "ម៉ាស៊ីនមេ",
    signOut = "ចាកចេញ",
    signOutTitle = "ចាកចេញពីគណនី?",
    signOutMessage = "អ្នកនឹងត្រូវបញ្ចូលឈ្មោះអ្នកប្រើ និងពាក្យសម្ងាត់ម្តងទៀតដើម្បីចូលប្រើ។",
    cancel = "បោះបង់",
    save = "រក្សាទុក",
    saving = "កំពុងរក្សាទុក…",
    footerBrand = "RUPP Pay · សាកលវិទ្យាល័យភូមិន្ទភ្នំពេញ",

    homeTuitionTitle = "សមតុល្យថ្លៃសិក្សា",
    homePayNow = "បង់ប្រាក់ឥឡូវ",
    homeTopUp = "បញ្ចូលប្រាក់",
    homeHistory = "ប្រវត្តិ",
    homeRecentPayments = "ការបង់ប្រាក់ថ្មីៗ",
    homeCampusCards = "កាតសិស្សឆ្លាតវៃ",
    payTitle = "ការបង់ប្រាក់",
    paySubtitle = "ថ្លៃសិក្សា និងសេវាកម្មសាកលវិទ្យាល័យ",
    historyTitle = "ប្រវត្តិការបង់ប្រាក់",
    historySubtitle = "ថ្លៃសិក្សា និងសេវាកម្មសាកលវិទ្យាល័យ",
    loginSignIn = "ចូលគណនី",
    loginSubtitle = "សាកលវិទ្យាល័យភូមិន្ទភ្នំពេញ",
    notificationsTitle = "ការជូនដំណឹង",
    markAllRead = "អានទាំងអស់"
)

val LocalRuppStrings = staticCompositionLocalOf { EnStrings }
