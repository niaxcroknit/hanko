plugins {
    id("com.android.application")
}

android {
    namespace = "com.niaxcroknit.hankoknit"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.niaxcroknit.hankoknit"
        minSdk = 24
        targetSdk = 36
        // 스토어에 새로 올릴 때마다 versionCode를 1씩 올려 주세요.
        versionCode = 4
        versionName = "1.0.3"
    }

    buildTypes {
        release {
            // 코드 줄이기(R8): 앱이 작아지고 Play Console의 최적화 경고가 없어져요
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    buildFeatures {
        buildConfig = true   // ▶ 실행이면 테스트 광고, 출시용이면 진짜 광고
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation("com.google.android.gms:play-services-ads:25.5.0")   // 첫 화면 배너 광고
    implementation("androidx.webkit:webkit:1.12.1")
}
