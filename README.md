![Preview](1.PNG)


Sure! Let me break it down in 5 simple lines regarding your companion object and localization:

companion object { val employeeList = mutableListOf<Employee>() } → shared static-like storage for all employees across activities.

When you create a new Employee and add it:

employeeList.add(Employee(...))


→ It’s stored in the companion object so all activities can access the same list.

Strings like getString(R.string.added_success) → automatically fetch localized text based on current language.

Language selection in LanguageActivity updates BaseActivity.currentLang → which applies locale in attachBaseContext(), affecting all getString() calls.

So whenever you show a Toast or set a string, Android fetches the correct string from the English or Urdu strings.xml based on the current locale.

Basically:

Companion object → shared data (employeeList)

getString(R.string.*) → fetch localized text automatically

BaseActivity + currentLang → applies the chosen language across screens