# Auto Ride Pro (Android starter project)

## இது என்ன செய்கிறது?
- மூன்று சேவைகளுக்கும் ஒரே விதி: குறைந்தபட்ச கட்டணம் ₹100; அதிகபட்ச pickup தூரம் 2 km (இயல்புநிலை). Settings-ல் மாற்றலாம்.
- Android Notification Listener மூலம் Rapido / Uber / Ola போன்ற package பெயர்களிலிருந்து வரும் notification உரையை log-ல் கண்காணிக்கிறது.
- இது ஒரு பாதுகாப்பான ஆரம்ப prototype மட்டுமே.

## இது இன்னும் செய்யாதவை
- Ride details-ஐ நம்பகமாக parse செய்வது இல்லை.
- Ride-ஐ தானாக Accept செய்வது இல்லை.
- Uber / Ola / Rapido-வின் private API-களை அணுகுவது இல்லை.
- Accessibility மூலம் button-களை தானாக அழுத்துவது இல்லை.

மூன்று சேவைகளின் app விதிமுறைகள், அதிகாரப்பூர்வ API/partner அனுமதி, notification format ஆகியவை உறுதிப்படுத்தப்படாமல் auto-accept செய்வது தவறான booking அல்லது account restriction ஏற்படுத்தலாம்.

## Android Studio-ல் திறப்பது
1. ZIP-ஐ extract செய்யவும்.
2. Android Studio-ல் `AutoRidePro` folder-ஐ Open செய்யவும்.
3. Gradle sync முடிந்ததும் Run செய்யவும்.
4. App-ல் `Notification Access அனுமதி திற` என்பதை அழுத்தி Android Settings-ல் இந்த app-க்கு Notification Access கொடுக்கவும்.
5. குறைந்தபட்ச கட்டணம் / pickup தூரத்தை அமைத்து Save செய்யவும்.

## Build
Android Studio-வின் Build > Build Bundle(s) / APK(s) > Build APK(s) பயன்படுத்தவும்.

## அடுத்த கட்டத்திற்கு தேவை
உங்கள் போனில் உள்ள driver app-களின் சரியான பெயர்/பதிப்பு, Ride notification-ல் காட்டப்படும் fields, மேலும் ஒவ்வொரு platform-க்கும் அதிகாரப்பூர்வமாக அனுமதிக்கப்பட்ட integration விவரங்கள்.
