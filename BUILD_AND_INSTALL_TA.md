# Auto Ride Pro — APK உருவாக்கி Samsung A54-ல் நிறுவுவது

## இப்போதைய நிலை
இந்த ZIP Android Studio project source code. இந்த சூழலில் Android SDK / Gradle நிறுவப்படாததால் APK-ஐ இங்கே நேரடியாக compile செய்ய முடியவில்லை. இந்த project-ல் GitHub Actions workflow சேர்க்கப்பட்டுள்ளது; அதைப் பயன்படுத்தி APK build செய்யலாம்.

## GitHub மூலம் APK build
1. ZIP-ஐ extract செய்யவும்.
2. GitHub-ல் புதிய repository உருவாக்கவும்.
3. Extract செய்த project-இன் எல்லா files-ஐ repository-க்கு upload/commit செய்யவும். `.github/workflows/android-apk.yml` கோப்பும் சேர வேண்டும்.
4. Repository-யில் Actions tab திறக்கவும்.
5. `Build Auto Ride Pro APK` workflow-ஐ தேர்ந்தெடுத்து `Run workflow` அழுத்தவும்.
6. Build வெற்றியடைந்ததும் workflow run-ஐத் திறந்து Artifacts பகுதியில் `Auto-Ride-Pro-debug-apk` பதிவிறக்கவும்.
7. ZIP artifact-ஐ extract செய்து `app-debug.apk` பெறவும்.

## Samsung Galaxy A54-ல் install
1. APK-ஐ போனுக்கு மாற்றவும்.
2. Files / My Files-ல் APK-ஐத் திறக்கவும்.
3. Android கேட்டால் அந்த source-க்கு `Install unknown apps` அனுமதியை மட்டும் வழங்கவும்.
4. Install செய்து Auto Ride Pro திறக்கவும்.
5. App-ல் `Notification Access அனுமதி திற` அழுத்தவும்.
6. Android Settings-ல் Auto Ride Pro-க்கு Notification access-ஐ நீங்களே enable செய்யவும்.

## மூன்று Driver Apps notification சோதனை
1. Rapido Captain, Uber Driver, Ola Driver ஆகியவற்றை தனித்தனியாகத் திறந்து சோதனை notification வருமாறு செய்யவும்.
2. Auto Ride Pro-வின் notification access இயக்கப்பட்டுள்ளதா பார்க்கவும்.
3. Android Studio Logcat-ல் `AutoRideAssistant` tag தேடவும்.
4. ஒவ்வொரு app notification-மும் log-ல் கிடைக்கிறதா பதிவு செய்யவும்.

குறிப்பு: Android-ன் notification access அனுமதி பயனரால் கைமுறையாக வழங்கப்பட வேண்டும். Notification content எல்லா app version-களிலும் ஒரே மாதிரி இருக்காது.

## Automatic Accept — வரம்புகள்
இந்த project தற்போது notification text-ஐ log செய்கிறது; தானாக Accept செய்யாது. Uber / Ola / Rapido-வின் அதிகாரப்பூர்வமாக அனுமதிக்கப்பட்ட driver/partner API அல்லது எழுத்துப்பூர்வ அனுமதி கிடைத்தால் மட்டுமே அதற்கான integration-ஐ உருவாக்க முடியும். தனிப்பட்ட driver apps-ஐ Accessibility மூலம் தானாக click செய்வது தவறான booking, பாதுகாப்பு சிக்கல் அல்லது account restriction ஏற்படுத்தக்கூடும்; எனவே இந்த prototype-ல் அத்தகைய bypass சேர்க்கப்படவில்லை.

ஒவ்வொரு சேவையிடமும் கேட்க வேண்டியது:
- Driver ride-request API / partner integration கிடைக்கிறதா?
- Ride offer details மற்றும் accept endpoint-க்கு அணுகல் தரப்படுகிறதா?
- Third-party dispatch/automation அனுமதிக்கப்படுகிறதா?
- API credentials, sandbox மற்றும் production approval நடைமுறை என்ன?

அந்த அதிகாரப்பூர்வ ஆவணங்கள் அல்லது அனுமதி விவரங்கள் கிடைத்ததும், அவற்றின் விதிமுறைகளுக்குள் integration செய்யலாம்.
