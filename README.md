
# Nogometni katalog (NavigationShowcaseApp)

Android app for the "Razvoj mobilnih aplikacij – Naloga 8" assignment (user navigation and menus).
A football catalog for browsing clubs, players and stadiums.

## Features
- Navigation drawer (DrawerLayout + NavigationView) with header and icons
- 3 tabs: Clubs, Players, Stadiums (TabLayout + ViewPager2 + fragments)
- RecyclerView with list and grid view
- Search (SearchView), sorting by name and year, filtering by category and favorites
- Context menu on long press: Edit, Share, Delete, Favorite, Copy
- Options menu with action bar icons and an overflow menu
- Share (Intent.ACTION_SEND), copy to clipboard (ClipboardManager)
- Delete confirmation (AlertDialog)
- About dialog
- Back / Up / Lateral / Descendant navigation

## Tech
- Java
- Android Studio
- Material Components, AndroidX (RecyclerView, ViewPager2, DrawerLayout)
- Min SDK: 24

## Project structure
app/src/main/java/com/example/usernavigation/
  MainActivity.java          - drawer, tabs, options menu
  TabsPagerAdapter.java      - ViewPager2 adapter
  BaseCategoryFragment.java  - shared tab logic and context menu
  ClubsFragment.java
  PlayersFragment.java
  StadiumsFragment.java
  FootballAdapter.java       - RecyclerView adapter (list/grid, search, sort)
  FootballItem.java          - data model
  SampleData.java            - starting data

app/src/main/res/
  layout/  - activity_main, app_bar_main, fragments, list/grid items, drawer header
  menu/    - drawer_menu, main_menu, context_menu
  values/  - strings, colors

## Run
1. Clone the repo:
   git clone <repo-url>
2. Open the project in Android Studio
3. Sync Gradle
4. Run on an emulator or a physical device

## Author
Maj – Elektrotehniška in računalniška šola Nova Gorica

# Images
<img width="270" alt="Screenshot_20261207_094153_UserNavigation" src="https://github.com/user-attachments/assets/cca0d570-e0da-4f59-93d4-9e194d458d72" />
<img width="270"  alt="Screenshot_20261207_094203_UserNavigation (1)" src="https://github.com/user-attachments/assets/fff0831b-fdcd-45e2-8252-15239d5eeab2" />
<img width="270"  alt="Screenshot_20261207_094153_UserNavigation (1)" src="https://github.com/user-attachments/assets/7d9811ef-26da-4a83-bab0-c8587b62d923" />
<img width="270" alt="Screenshot_20261207_094150_UserNavigation (1)" src="https://github.com/user-attachments/assets/2df1cd73-d64e-4ec1-9acd-5e15b2140aa3" />
