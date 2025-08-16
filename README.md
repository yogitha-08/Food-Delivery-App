# FoodieExpress - Complete Food Delivery Android App

## 🍔 App Overview
FoodieExpress is a fully functional food delivery Android application built with Kotlin and modern Android development practices.

## ✨ Features
- ✅ **OTP Authentication** with 6 sample codes
- ✅ **Multi-City Support** (Chennai, Bangalore, Delhi, Mumbai, Kolkata)
- ✅ **25 Unique Stores** (5 per city with different specialties)
- ✅ **6 Food Items** with dynamic pricing across stores
- ✅ **Shopping Cart** with quantity management
- ✅ **Order Processing** with bill calculation
- ✅ **Beautiful Material Design 3 UI**

## 🧪 Test Data

### Sample OTPs (Any of these will work):
- `123456`
- `111111` 
- `000000`
- `654321`
- `999999`
- `888888`

### Cities & Sample Stores:
**Chennai:** South Spice Corner, Marina Food Hub, Chennai Express Kitchen, Dosa Palace, Chettinad Kitchen
**Bangalore:** Garden City Bites, Techie's Tiffin, Bangalore Biriyani House, Silicon Valley Snacks, Mysore Delights
**Delhi:** Capital Kitchen, Delhi Street Food, Mughlai Darbar, Connaught Cafe, Chandni Chowk Corner
**Mumbai:** Bollywood Bites, Marine Drive Meals, Local Train Tiffin, Gateway Grills, Vada Pav Junction
**Kolkata:** City of Joy Kitchen, Park Street Pantry, Howrah Bridge Bites, Rosogolla Corner, Fish & Rice Paradise

### Food Items Available:
- **Pizza** (₹299 base, varies by store)
- **Burger** (₹149 base, varies by store)
- **French Fries** (₹99 base, varies by store)
- **Coke** (₹45 base, varies by store)
- **Momos** (₹120 base, varies by store)
- **Sandwich** (₹89 base, varies by store)

## 🚀 Quick Start

### Prerequisites
- Android Studio Flamingo or later
- Minimum SDK: API 24 (Android 7.0)
- Target SDK: API 34 (Android 14)

### Installation Steps
1. **Extract** the project folder
2. **Open Android Studio**
3. **Import Project** → Select the FoodieExpress folder
4. **Wait for Gradle sync** to complete
5. **Run** the app on device/emulator

### First Run
1. Enter any 10-digit mobile number
2. Click "Send OTP"
3. Enter any of the sample OTPs listed above
4. Click "Verify" to proceed

## 🏗️ Architecture
- **Pattern:** MVVM (Model-View-ViewModel)
- **UI:** Material Design 3 Components
- **Storage:** SharedPreferences with Gson
- **Navigation:** Intent-based with data passing

## 📱 App Flow
1. **OTP Verification** → Enter mobile & verify OTP
2. **Location Selection** → Choose city & store
3. **Food Menu** → Browse items & add to cart
4. **Shopping Cart** → Review items & enter address
5. **Order Confirmation** → Final order summary

## 📁 Project Structure
```
FoodieExpress/
├── app/
│   ├── src/main/
│   │   ├── java/com/foodie/express/
│   │   │   ├── activities/      # All screen activities
│   │   │   ├── adapters/        # RecyclerView adapters
│   │   │   ├── models/          # Data classes
│   │   │   └── utils/           # Helper classes
│   │   ├── res/
│   │   │   ├── drawable/        # Icons & backgrounds
│   │   │   ├── layout/          # XML layouts
│   │   │   └── values/          # Colors, strings, themes
│   │   └── AndroidManifest.xml
│   └── build.gradle             # App dependencies
├── build.gradle                 # Project config
└── README.md                    # This file
```

## 🎨 Design Features
- **Modern UI** with Material Design 3
- **Custom Orange Theme** (#FF6B35)
- **Smooth Animations** and transitions
- **Responsive Layouts** for all screen sizes
- **Beautiful Cards** and components

## 🧪 Testing
- Test with all 6 sample OTPs
- Try different cities and stores
- Add/remove items from cart
- Complete full order flow
- Test with different mobile numbers

## 🔧 Technical Details
- **ViewBinding** enabled for efficient view access
- **Gson** for JSON serialization
- **SharedPreferences** for data persistence
- **RecyclerView** for efficient list rendering
- **Material Components** for consistent UI

## 🌟 Ready to Run!
This project is **100% complete** and ready to run. Simply import into Android Studio and start testing immediately!

**Happy Coding! 🚀**
