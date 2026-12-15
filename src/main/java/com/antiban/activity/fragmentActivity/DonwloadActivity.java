package com.antiban.activity.fragmentActivity;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


import com.antiban.activity.R;
import android.support.v4.app.Fragment;
import android.support.v7.widget.CardView;
import android.view.View.OnClickListener;
import android.app.AlertDialog;
import android.view.WindowManager;
import android.graphics.drawable.ColorDrawable;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.AbsListView.LayoutParams;
import android.widget.TextView;
import android.widget.ProgressBar;
import com.antiban.activity.image.Utils;

import com.downloader.PRDownloader;
import com.downloader.Status;
import com.downloader.OnStartOrResumeListener;
import com.downloader.OnPauseListener;
import com.downloader.OnCancelListener;
import com.downloader.OnProgressListener;
import com.downloader.Progress;
import com.downloader.OnDownloadListener;
import android.widget.Toast;
import com.downloader.Error;
import com.antiban.activity.image.DownloadApp;
import android.widget.Button;
import com.downloader.PRDownloaderConfig;


public class DonwloadActivity extends Fragment {

    View fragdownload;
    AlertDialog alert;
    
    CardView cardagl32,cardagl64,cardakr32,cardakr64,
    cardavn32,cardavn64,cardatw32,cardatw64,
    cardogl32,cardogl64,cardokr32,cardokr64,
    cardovn32,cardovn64,cardotw32,cardotw64;
    
    Button btnsagl32,btnsagl64,btnsakr32,btnsakr64,
    btnsavn32,btnsavn64,btnsatw32,btnsatw64,
    btnsogl32,btnsogl64,btnsokr32,btnsokr64,
    btnsovn32,btnsovn64,btnsotw32,btnsotw64;
    
    Button btncagl32,btncagl64,btncakr32,btncakr64,
    btncavn32,btncavn64,btncatw32,btncatw64,
    btncogl32,btncogl64,btncokr32,btncokr64,
    btncovn32,btncovn64,btncotw32,btncotw64;
    
    TextView mbagl32,mbagl64,mbakr32,mbakr64,
    mbavn32,mbavn64,mbatw32,mbatw64,
    mbogl32,mbogl64,mbokr32,mbokr64,
    mbovn32,mbovn64,mbotw32,mbotw64;
    
    TextView pnagl32,pnagl64,pnakr32,pnakr64,
    pnavn32,pnavn64,pnatw32,pnatw64,
    pnogl32,pnogl64,pnokr32,pnokr64,
    pnovn32,pnovn64,pnotw32,pnotw64;
    
    Progress loadagl32,loadagl64,loadakr32,loadakr64,
    loadavn32,loadavn64,loadatw32,loadatw64,
    loadogl32,loadogl64,loadokr32,loadokr64,
    loadovn32,loadovn64,loadotw32,loadotw64;
    
    ProgressBar pbagl32,pbagl64,pbakr32,pbakr64,
    pbavn32,pbavn64,pbatw32,pbatw64,
    pbogl32,pbogl64,pbokr32,pbokr64,
    pbovn32,pbovn64,pbotw32,pbotw64;
    
    int agl32,agl64,akr32,akr64,
        avn32,avn64,atw32,atw64,
        ogl32,ogl64,okr32,okr64,
        ovn32,ovn64,otw32,otw64;
    
    
        
    String urlAGL32 = "https://apkcombo.com/r2?u=https%3A%2F%2Fapks.55c8fc18511f43b4a8fa7b4011e06de5.r2.cloudflarestorage.com%2Fcom.tencent.ig%2F2.6.0%2F17520.e218b0e90ffdbe6ed734c7c80fe9b579e6c6251a.apk%3Fresponse-content-disposition%3Dattachment%253B%2520filename%253D%2522PUBG%2520MOBILE_2.6.0_apkcombo.com.apk%2522%26response-content-type%3Dapplication%252Fvnd.android.package-archive%26X-Amz-Algorithm%3DAWS4-HMAC-SHA256%26X-Amz-Date%3D20230630T145907Z%26X-Amz-SignedHeaders%3Dhost%26X-Amz-Expires%3D7200%26X-Amz-Credential%3D3cb727b4cd4780c410b780ac7caa4da3%252F20230630%252Fauto%252Fs3%252Faws4_request%26X-Amz-Signature%3Da1a4d4e5baf056d53ffdd1ff996e6c21239579b8490b5be0f476872e8fdd63f3&fp=255a24b5a8e85d0a232e6bd567f15a08&ip=103.142.241.114";
    String urlAKR32 = "https://apkcombo.com/r2?u=https%3A%2F%2Fapks.55c8fc18511f43b4a8fa7b4011e06de5.r2.cloudflarestorage.com%2Fcom.pubg.krmobile%2F2.6.0%2F17520.538898bcb2aaab555b61b03dc264536d62a8d23f.apk%3Fresponse-content-disposition%3Dattachment%253B%2520filename%253D%2522PUBG%2520Mobile%2520KR_2.6.0_apkcombo.com.apk%2522%26response-content-type%3Dapplication%252Fvnd.android.package-archive%26X-Amz-Algorithm%3DAWS4-HMAC-SHA256%26X-Amz-Date%3D20230630T150421Z%26X-Amz-SignedHeaders%3Dhost%26X-Amz-Expires%3D7200%26X-Amz-Credential%3D3cb727b4cd4780c410b780ac7caa4da3%252F20230630%252Fauto%252Fs3%252Faws4_request%26X-Amz-Signature%3Ddd32bfd6d7c61338e82404acffbb09c7c9ee06313a6bf3df8e291a8cade68135&fp=255a24b5a8e85d0a232e6bd567f15a08&ip=103.142.241.114";
    String urlAVN32 = "https://download.apkcombo.com/com.vng.pubgmobile/PUBG%20MOBILE%20VN_2.6.0_apkcombo.com.apk?ecp=Y29tLnZuZy5wdWJnbW9iaWxlLzIuNi4wLzE3NTIxLjExOWIzNGYxNDRlYzNiNTEwMjMwMTkxNzM1MTQ4YzFjZmE1MGFlZTQuYXBr&iat=1688137580&sig=ab8530aaa5b6a955326c1d77bde330ce&size=96421961&from=cf&version=latest&lang=id&fp=255a24b5a8e85d0a232e6bd567f15a08&ip=103.142.241.114";
    String urlATW32 = "https://apkcombo.com/r2?u=https%3A%2F%2Fapks.55c8fc18511f43b4a8fa7b4011e06de5.r2.cloudflarestorage.com%2Fcom.rekoo.pubgm%2F2.6.0%2F17520.f6b3a51a9f9f165d0bae6d60f3302ff8b9f3c8b2.apk%3Fresponse-content-disposition%3Dattachment%253B%2520filename%253D%2522PUBG%2520MOBILE%2520TW_2.6.0_apkcombo.com.apk%2522%26response-content-type%3Dapplication%252Fvnd.android.package-archive%26X-Amz-Algorithm%3DAWS4-HMAC-SHA256%26X-Amz-Date%3D20230630T150905Z%26X-Amz-SignedHeaders%3Dhost%26X-Amz-Expires%3D7200%26X-Amz-Credential%3D3cb727b4cd4780c410b780ac7caa4da3%252F20230630%252Fauto%252Fs3%252Faws4_request%26X-Amz-Signature%3D3b0e75c0affdd6ca8ced54e79de1deda85bb5489fe106cc884965c4f47b5b7d4&fp=255a24b5a8e85d0a232e6bd567f15a08&ip=103.142.241.114";
    String urlAGL64 = "https://apkcombo.com/r2?u=https%3A%2F%2Fapks.55c8fc18511f43b4a8fa7b4011e06de5.r2.cloudflarestorage.com%2Fcom.tencent.ig%2F2.6.0%2F17525.b8d14e5f9869a8ef15c5ca81169c6a1cf2aff152.apk%3Fresponse-content-disposition%3Dattachment%253B%2520filename%253D%2522PUBG%2520MOBILE_2.6.0_apkcombo.com.apk%2522%26response-content-type%3Dapplication%252Fvnd.android.package-archive%26X-Amz-Algorithm%3DAWS4-HMAC-SHA256%26X-Amz-Date%3D20230630T145907Z%26X-Amz-SignedHeaders%3Dhost%26X-Amz-Expires%3D7200%26X-Amz-Credential%3D3cb727b4cd4780c410b780ac7caa4da3%252F20230630%252Fauto%252Fs3%252Faws4_request%26X-Amz-Signature%3Db6410ccf9e6913cbfed03ff83620976f953e33acfcc563dd780f7630c0c4d117&fp=255a24b5a8e85d0a232e6bd567f15a08&ip=103.142.241.114";
    String urlAKR64 = "https://apkcombo.com/r2?u=https%3A%2F%2Fapks.55c8fc18511f43b4a8fa7b4011e06de5.r2.cloudflarestorage.com%2Fcom.pubg.krmobile%2F2.6.0%2F17525.3904d8936f76c36864e8aa58671fb40a785f18da.apk%3Fresponse-content-disposition%3Dattachment%253B%2520filename%253D%2522PUBG%2520Mobile%2520KR_2.6.0_apkcombo.com.apk%2522%26response-content-type%3Dapplication%252Fvnd.android.package-archive%26X-Amz-Algorithm%3DAWS4-HMAC-SHA256%26X-Amz-Date%3D20230630T150421Z%26X-Amz-SignedHeaders%3Dhost%26X-Amz-Expires%3D7200%26X-Amz-Credential%3D3cb727b4cd4780c410b780ac7caa4da3%252F20230630%252Fauto%252Fs3%252Faws4_request%26X-Amz-Signature%3D979e3f08f667e06e46eeb142f0f479be98658bf064a678fae3b56dc81794e235&fp=255a24b5a8e85d0a232e6bd567f15a08&ip=103.142.241.114";
    String urlAVN64 = "https://download.apkcombo.com/com.vng.pubgmobile/PUBG%20MOBILE%20VN_2.6.0_apkcombo.com.apk?ecp=Y29tLnZuZy5wdWJnbW9iaWxlLzIuNi4wLzE3NTI2LjhmZmRmZThlMzA1ZWNmNzY0Mjg1OTM4NTZkYjQ1ZmQ4ZDQ2ZjkxMTEuYXBr&iat=1688137580&sig=5a362673b0d713f9b25edc1262ed7287&size=106456240&from=cf&version=latest&lang=id&fp=255a24b5a8e85d0a232e6bd567f15a08&ip=103.142.241.114";
    String urlATW64 = "https://apkcombo.com/r2?u=https%3A%2F%2Fapks.55c8fc18511f43b4a8fa7b4011e06de5.r2.cloudflarestorage.com%2Fcom.rekoo.pubgm%2F2.6.0%2F17525.6710eee80f75441013cd0b92667185a4cef0ea1b.apk%3Fresponse-content-disposition%3Dattachment%253B%2520filename%253D%2522PUBG%2520MOBILE%2520TW_2.6.0_apkcombo.com.apk%2522%26response-content-type%3Dapplication%252Fvnd.android.package-archive%26X-Amz-Algorithm%3DAWS4-HMAC-SHA256%26X-Amz-Date%3D20230630T150905Z%26X-Amz-SignedHeaders%3Dhost%26X-Amz-Expires%3D7199%26X-Amz-Credential%3D3cb727b4cd4780c410b780ac7caa4da3%252F20230630%252Fauto%252Fs3%252Faws4_request%26X-Amz-Signature%3D8f99612c7ec18417291f783c57ef3f1277cd3226c2507641d8a37acbdda5554d&fp=255a24b5a8e85d0a232e6bd567f15a08&ip=103.142.241.114";
    String urlOGL32 = "https://gcdn.androidcombo.com/com.tencent.ig/main.17520.com.tencent.ig.obb?ecp=P3Rva2VuPUFPVENtMFFlZFFfYTlqTXJvclhka05nNF9Cc0ZYTFVsVUE4TUdGVVJOOElSTHZZeE1RQ1E3WXhwemJtNVUwNGdSSFlMemtPQ3ZBWHNhNUJsS1pBN0FyWlhpZERRUDUtaGpBOHZRaDJNbktiSTd1VW9oY0hzRnp0Zm9UcUd5OVNWY3dTX1lZMHV5VXZFNGkxakJpbkNWT2JNRU4ybGlRWWhhSW42eTg0bk5ya1g1OUpyUGZEclFkeURFckxfS3VJWDVueXVhUDQ3LU9XNmtYTkRtOXdGNzZqeHllbzdUZmNWQ0ZMblNrNGtHVVVOaWZwQjcxSDVIZkxMeWIwWUFpTlhiOWlrTnBhbFNrVkVxdjRNUGc4enZiZ3pLQjkxVEU0YVhjdDh2T3hreVBaV1BuY2I1NWQtVmpZczVSWVR5R0hhMHh5by1hbnI1TlYybXlmaGFrMzBMUDFUbnlJQWhIc0lLWDNHZ2xkQm9NeUUzRkJacHZrRjJzdWdleVRqejNDMTM4QzNINkRuMjVrWk5iN2ZtaXBHcDIwUzMtdyZjcG49eTRVellxTmRsNXFQSjk5Yw==&iat=1688138219&sig=9906edb835f1dbec372826f1edea2187&lang=en&fp=255a24b5a8e85d0a232e6bd567f15a08&ip=103.142.241.114";
    String urlOKR32 = "https://gcdn.androidcombo.com/com.pubg.krmobile/main.17520.com.pubg.krmobile.obb?ecp=P3Rva2VuPUFPVENtMFRsUW81TVBFMUxHV2pmTTRPWVBKbmJWa2tzVnN4VnhGcE5EQWVDVmlSTVQyejFyanhUYmxhTTN2RmFQdmNxMXNSWkNVcWYzLWQ5SC14N1UtbldpTURPVmxkRFRaOXFzbmtIeWZTUW02cXR1Y3lESFRGODl5cUJBd25Oa1N2eExSWjRXMVdodzJVeHZ2VGpKUE42ZU1nTzZVV3lJckNwT21TbnpCM3BhZ0xvVFN5eUJ3WmZ1M0N2eHVkNHlhWi1zUllkak1CU1oxcWIwSzhqVmFfMXdQcmhsdVduak43c2pWZUpPclMzRGhnU0RWODRYN1NveU5URzV2R3J0djR5TlVQaEY1WXBLOXlGZnFJOEFIcFlJSDg3Y2Q0a3Y1UWdPNEhjLVZtemt3T0Y2eGxpLUo1TS12eFVDVHZNNEtrT3JYbFBJWnNaUTJ6WXdPa2hLWDFzaXVfel9rT1NGMGVHV3VFWDhRQTFfYmpoZk9PbTNNQ0VaWFFQUkpZdVBHclBVNnRpaDYwalRVT3JxSU5OR3hPdE9naUkwdFlaJmNwbj1MVTBXVnladjM4b0M3Z0Ji&iat=1688138248&sig=d458e86d89656656bc6f4be0da9de523&lang=en&fp=255a24b5a8e85d0a232e6bd567f15a08&ip=103.142.241.114";
    String urlOVN32 = "https://gcdn.androidcombo.com/com.vng.pubgmobile/main.17521.com.vng.pubgmobile.obb?ecp=P3Rva2VuPUFPVENtMFFVcWo4MUROcTJvVEY3bVRhcldxSjZPOHBsd0FuRHZ3STRYakRUTEp5c095b0JtT3RFOVZKa2tIdi1rNnk5NXlJLWdYQTY2NFYtM0J4bzJONTU5MWc3aFE3My1wVi1YSjNGVlpfMXZUQ3BSeVBPUUZOcjFkeEczeXJEOTdta3JzWnFPMkg1cENrQXI0c0h0ZVF4VWwxZ01XMnAwSHg3REU1LVktSTRWNGR1ZFpkZlNsazhQSVZvS1JCVU1SdUNoUFMtQXl6cGxmaFhBcjNpTTJZVkxobnRQZFFuYnlJQnhpeFVYMXZpSGdPSWNoNXlaOWRFVnhHcWRndEowQk1Qd2lxeFZHVDFQUGtZaG01VHVqTHN3bFUta3pFQkpCMFU0ZE81WER6UnNYNTR6QzBXV1NoMXZCNFRZNHA2cXVCaUttOGNGRUc4aHg5QmhNRHNSM2ZVbjFIa3d5S25oejJ6VXlXSU5BRFdFMjRCYTUybkp3UV9rQzA3THliTlNFenVUdzlra2JUTFM3OHVWc0ZpSzNfNzB6UjBRWVFiTVEmY3BuPVBkVmQzSHNWeVl0UkNaUlg=&iat=1688138485&sig=8a610ae3fa107c8b87dd454559401d5c&lang=en&fp=255a24b5a8e85d0a232e6bd567f15a08&ip=103.142.241.114";
    String urlOTW32 = "https://gcdn.androidcombo.com/com.rekoo.pubgm/main.17520.com.rekoo.pubgm.obb?ecp=P3Rva2VuPUFPVENtMFRvLUNqMnoyRDZERjR5dzl3QnBEeW05YW5PU2JNX0ZvS1VLQjRDSW1PZlp6QjJQOTNxQUxQaHhyMzBqeTNiOER3Y05DVW56dWR6MkhaS3NCQUN4UjRRVXFscWliQkJZbkNfYWMtYkg0eXI2SndWSllpbkpmLU10UHh5cUtuT3daMjlqbWdFZUJCdzNCWUdjam9oeEdMQW9semRWZVB4S2lkd21ETUhrUFdFRVEybFFYQVFOUDNTbnFORWVIenJjSFJVUENsdkhwZlg3YzdiNlp4cTJTOVFGTGFVbmQxQWRWV21MUE56QWJkaFBOTFA4eGlzaGszT3pwb2EtZGlYcTRRZjE4bW5pdDFCS090Q1pLOXdjWE1LenhnYmUzTG1ZVFFnTmdUTGVqWHBZNWU1TWs5V3AtWEt4b2Q0NEVjZXlmZ1NnRXFyYjRWb3ZKT1lTVXVaaG5Ib0VQOTdET0xzUkZRVVZrRk82S25GRThKc0RxTFBCYUZORnFQRUJZVDlTbklWTVpJZ1RCcnRpeE1uZElBZ1g5Tk0mY3BuPUxBZVJjbHdNYUhpZW9ybnk=&iat=1688138073&sig=a171e6e42cd44189aab745c1a9ad25fd&lang=en&fp=255a24b5a8e85d0a232e6bd567f15a08&ip=103.142.241.114";
    String urlOGL64 = "https://gcdn.androidcombo.com/com.tencent.ig/main.17525.com.tencent.ig.obb?ecp=P3Rva2VuPUFPVENtMFFGTDltbEEtRDNzX0V4Rnl1YzAybS1BZ0JKQWYyMGpvTlh2S0xtSDdVY0NlVXpHQ0NrdDcxMHRKT0FYeS1yTlh4TERzWXFwdXVYbWcyVWpOaXNHUHFxdk9kX1FuODc4SHBHY2NDT05Oa0wyLTFDcUl6UHlDSzVFS2NpaThuS0NtTmNORm4wOEMzeW1HVTJEWVBvaVRNUXRtdkVyOTBWUzlKLUNKMkdtVUtrdHhjMjZBbFM3bERpRzBXSDNWZUhmdUJabmVoVkhuX04xdHp2YjNtcnpBNU1sUXRDU2dJcnV3V3RuWnFPNHVsekNFMXduTFFBUHVYcllVc2Z2dGhmNk9KVVZUeHpINlJCMFQ0U3hObzI2djlVdFR5cW9KbWFobTZiZnZna2dPd1k3ZWV5dXQyMmpaZUh0WngtaDlqcDdRUEk0WUdDVVJNSlJsd1dkdXB5cHh0bVFlX3lXaE5WcEoxeUdsZ3ZJV2ExUnBKRnNGQWtNQS1QZTI4WURxMUlGcUVha053bjNNdlVobzVmUkFCbkhmayZjcG49NHRJNXZ5c0pzaXVoVVRPRw==&iat=1688138189&sig=48683c82852ca61cd592dc163ccb807a&lang=en&fp=255a24b5a8e85d0a232e6bd567f15a08&ip=103.142.241.114";
    String urlOKR64 = "https://gcdn.androidcombo.com/com.pubg.krmobile/main.17525.com.pubg.krmobile.obb?ecp=P3Rva2VuPUFPVENtMFR0NFQ0VXdwblo0NzVUODhXZklLZjFMTlZZaExmUlBGU1hUY01ERVFFOGhxOHpRa2pnc0E3WTR6cV9fa2lwU0ZJS3BPNEpXdDVDZHR6eEhXNXo1eXFVWkVyWFFJUVJVWDRDSVhYeHd1MXhQd0RiMmRmWmdBeTV2Z241ajlDNm4zUW1QakRNM0FLY3NDOHJsOVJEUG9Cb0lZeENjdFlOMXg1WXlwbmI4VFlzYWRaeUtvSDdHYzY2elBSNHhYNXJzRzFDQWtQODk1azhvVV9LU2F3Y2tLbWI4ZElqLTZUNThnTGtSR2tzdTdpblFCQmVjV0ZSbVBTWnFzcEd4SFo1TndJTC0xM3hDMTJpRVl2QWNFWWtRcVBLazFqdmdJQ1FSeUJhQi1udzZHMmFTVXF3VlNpZ2FnU3dBMHN6QlRIMWhzd2VwMHduQnZSckE3ZlJqcU9Jb0NRZUhBYlV3TzNVV0JkV0JWbzA4MEJKaXJ0cXVZeUJCX2gwWF8yQkhYcmRlYWRwLW1oOTFab1JLVlBCN0l6MWQ4SEl2ZDA1JmNwbj1IM3FZN3MzdTRHQXFubVBw&iat=1688138275&sig=857f3a14d9d58769e4af6284f6604cf2&lang=en&fp=255a24b5a8e85d0a232e6bd567f15a08&ip=103.142.241.114";
    String urlOVN64 = "https://gcdn.androidcombo.com/com.vng.pubgmobile/main.17526.com.vng.pubgmobile.obb?ecp=P3Rva2VuPUFPVENtMFJ4UlV6ZHpkbXpFVHJ4NHI0UXdxODRjMjRLR0JXNjVpLXlhNDBTWEZMb1F2VW1YYlhjUVVWejlpQ0xZZWpZQVJKMUlIdVpPdUZUTWdzdnk3M19XbnU4cXdYYzJSbU1rQUxOaW51M1U0UEZ0VnRaeHRYenZsMVM1MXRadG9lemZJSmJral85X1Z4UHVYak1EWXVuMmZycGhsUGNkd3QxTWY2aXZtSDR3MGFLZm9xbjdkbmVWLVJaeGVlOF9aUTV1VmZjR0ZOU0JmNFlaakRlQzYyUEN3anMydXhKNFE2cndXOE9UVlNCdmI4c3YxZG9aY0dSbjJmN3pJSUtnNkI2alNIUWJoSXdNOUxnSkUwR0lvSGRNQzMxbm1wQnFpa01aVEkzU1pjX3lLejdCejBtcWJaVGhJbXVWR2I2Q2lfbURBYVBhSkxwRlpRd2l3WE9lRVRRcFo5Y2Nnbm9JbThqR2JSSmZoSjRpYzF6R2QtaUFZaUZrNjRqRFFGanY0OXpXWHpmWHp0MWN4UmhPMjZWX0x4cE9jSkVQUDJmdVEmY3BuPUFVa0Q0YXp3NF9zV3Nmci0=&iat=1688138435&sig=a8e26d3a50dbf7e403e87086120ad565&lang=en&fp=255a24b5a8e85d0a232e6bd567f15a08&ip=103.142.241.114";
    String urlOTW64 = "https://gcdn.androidcombo.com/com.rekoo.pubgm/main.17525.com.rekoo.pubgm.obb?ecp=P3Rva2VuPUFPVENtMFJyVG1ZVktrdy0tYlhoS0ljY1Awak1WM1JiM2RZNnFOWm1hcGctSDNxWDB5d1gxWmUtUzQ1c0lNWElYVUdIVTJRYkZNVnZVb09Db1pZbHlnYVZsN1ZMU0d0Q0owLS1fdlhZTlhiZmhHVEN0T3ljMU85YTJWYkx6eDEwSFFxS1FZS1YyNjdBOXJuMEJsZmhzSkRQSzBQSmRta2V2MnRaRlQzWjZSbVFzX2FOb0dfU1lZbTlUM19NQUV2NEgxNXplOERCX2NMbWRaZk84WlBEcWZNbjlqbnFFZkZkOHBKTnhRU2pHSnY4c3dWNVlDOEphWTEyREJ0ZU1UYnRMeFB6LVVuYVpNSkQyRHBFdW5IUkFuQjNZV3FsMkZZczFaSlMtNm54UlFVd2RYTzdSeXoxTWZmdXNYbFVRb2VYWmJtb0ZReUF4Yk14dXBWZUZVUmN1cEdWOFhWTGVCVl94bU9aX0xXcHNBN2Fac1l1cDd3MHFRd0g5SUZIaWkzUXF0eEtQWW5JX0FFS3dscVA4dVYwNTlyVHhvNnMmY3BuPXpZQTlTTmNsVUFEdWc1OGM=&iat=1688138031&sig=324f31075f5b3219a0545e60582637ac&lang=en&fp=255a24b5a8e85d0a232e6bd567f15a08&ip=103.142.241.114";
    
    
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) { fragdownload = inflater.inflate(R.layout.fragment_donwload, container, false);
        PRDownloaderConfig config = PRDownloaderConfig.newBuilder()
            .setDatabaseEnabled(true)
            .setReadTimeout(30000)
            .setConnectTimeout(30000)

            .build();
        PRDownloader.initialize(getActivity(), config);
        
        findid(); 
        clickcard();
        return fragdownload;

    }
    
    void findid(){
        cardakr64 = fragdownload.findViewById(R.id.cardapkkr64);
        cardokr64 = fragdownload.findViewById(R.id.cardobbkr64);
        cardakr32 = fragdownload.findViewById(R.id.cardapkkr32);
        cardokr32 = fragdownload.findViewById(R.id.cardobbkr32);
        cardavn64 = fragdownload.findViewById(R.id.cardapkvn64);
        cardovn64 = fragdownload.findViewById(R.id.cardobbvn64);
        cardavn32 = fragdownload.findViewById(R.id.cardapkvn32);
        cardovn32 = fragdownload.findViewById(R.id.cardobbvn32);
        cardatw64 = fragdownload.findViewById(R.id.cardapktw64);
        cardotw64 = fragdownload.findViewById(R.id.cardobbtw64);
        cardatw32 = fragdownload.findViewById(R.id.cardapktw32);
        cardotw32 = fragdownload.findViewById(R.id.cardobbtw32);
        cardagl64 = fragdownload.findViewById(R.id.cardapkgl64);
        cardogl64 = fragdownload.findViewById(R.id.cardobbgl64);
        cardagl32 = fragdownload.findViewById(R.id.cardapkgl32);
        cardogl32 = fragdownload.findViewById(R.id.cardobbgl32);
        
    }
    
    void clickcard(){
        cardakr64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    showdownakr64();
                }
            });
        cardokr64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    showdownokr64();
                }
            });
        cardakr32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    showdownakr32();
                }
            });
        cardokr32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    showdownokr32();
                }
            });
        cardavn64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    showdownavn64();
                }
            });
        cardovn64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    showdownovn64();
                }
            });
        cardavn32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    showdownavn32();
                }
            });
        cardovn32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    showdownovn32();
                }
            });
        cardatw64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    showdownatw64();
                }
            });
        cardotw64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    showdownotw64();
                }
            });
        cardatw32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    showdownatw32();
                }
            });
        cardotw32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    showdownotw32();
                }
            });
        cardagl64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    showdownagl64();
                }
            });
        cardogl64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    showdownogl64();
                }
            });
        cardagl32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    showdownagl32();
                }
            });
        cardogl32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    showdownogl32();
                }
            });
            
            
    }
    
    void showdownagl64(){
        alert = new AlertDialog.Builder(getActivity()).create();
        alert.setContentView(R.layout.donload_progress);
        alert.setView(alert.findViewById(R.id.rootdonlot));
        alert.setCancelable(true);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(alert.getWindow().getAttributes());     
        alert.getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT,ViewGroup.LayoutParams.WRAP_CONTENT);
        alert.getWindow().setAttributes(lp);
        alert.getWindow().setGravity(Gravity.BOTTOM);
        alert.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        alert.getWindow().getAttributes().windowAnimations = R.style.DownloadDialogAnimation;
        alert.show();
        
        pbagl64 = alert.findViewById(R.id.donload_progress);
        mbagl64 = alert.findViewById(R.id.embe);
        pnagl64 = alert.findViewById(R.id.persen);
        btnsagl64 = alert.findViewById(R.id.btnstartdon);
        btncagl64 = alert.findViewById(R.id.btncancel);
        
        if (Status.PAUSED == PRDownloader.getStatus(agl64)) {
            btnsagl64.setText("Resume");
            btncagl64.setEnabled(true);
            long progressPercent = loadagl64.currentBytes * 100 / loadagl64.totalBytes;
            pbagl64.setProgress((int) progressPercent);
            pnagl64.setText(String.valueOf((int) progressPercent) + "%");
            mbagl64.setText(Utils.getProgressDisplayLine(loadagl64.currentBytes, loadagl64.totalBytes));
        } else 
        if (Status.RUNNING == PRDownloader.getStatus(agl64)) {
            btnsagl64.setText("Pause");
            btncagl64.setEnabled(true);
            
        } 
        
        
        btnsagl64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    
                    if (Status.PAUSED == PRDownloader.getStatus(agl64)) {
                        PRDownloader.resume(agl64);
                        return;
                    } else 
                    if (Status.RUNNING == PRDownloader.getStatus(agl64)) {
                        PRDownloader.pause(agl64);
                        return;
                    }

                    pbagl64.setIndeterminate(true);



                    agl64 = PRDownloader.download(urlAGL64,"/storage/emulated/0/","XONTWOL GLOBAL 64BIT.apk")
                        .build()
                        .setOnStartOrResumeListener(new OnStartOrResumeListener(){
                            @Override
                            public void onStartOrResume() {
                                pbagl64.setIndeterminate(false);
                                pbagl64.setEnabled(true);
                                btncagl64.setEnabled(true);
                                btnsagl64.setText("pause");

                            }
                        })
                        .setOnPauseListener(new OnPauseListener(){

                            @Override
                            public void onPause() {
                                btncagl64.setEnabled(true);
                                btnsagl64.setText("resume");
                            }
                        })
                        .setOnCancelListener(new OnCancelListener(){
                            @Override
                            public void onCancel() {
                                btnsagl64.setText("start");
                                btncagl64.setEnabled(false);
                                pbagl64.setProgress(0);
                                pnagl64.setText("0%");
                                mbagl64.setText("0mb");
                                agl64 = 0;
                                pbagl64.setIndeterminate(false);


                            }
                        })
                        .setOnProgressListener(new OnProgressListener(){
                            @Override
                            public void onProgress(Progress p1) {
                                loadagl64 = p1;
                                long progressPercent = p1.currentBytes * 100 / p1.totalBytes;
                                pbagl64.setProgress((int) progressPercent);
                                pnagl64.setText(String.valueOf((int) progressPercent) + "%");
                                mbagl64.setText(Utils.getProgressDisplayLine(p1.currentBytes, p1.totalBytes));
                                pbagl64.setIndeterminate(false);
                                
                            }
                        })
                        .start(new OnDownloadListener(){
                            @Override
                            public void onDownloadComplete() {
                                btnsagl64.setEnabled(false);
                                btncagl64.setEnabled(false);
                                btnsagl64.setText("start");
                                

                            }

                            @Override
                            public void onError(Error p1) {
                                btnsagl64.setText("start");
                                btncagl64.setEnabled(false);
                                btnsagl64.setEnabled(true);
                                pbagl64.setProgress(0);
                                agl64 = 0;
                                mbagl64.setText("0mb / 0mb");
                                pnagl64.setText("0%");

                            }
                        });
                }
            });
        
        btncagl64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    PRDownloader.cancel(agl64);
                }
            });
	}
    
    void showdownogl64(){
        alert = new AlertDialog.Builder(getActivity()).create();
        alert.setContentView(R.layout.donload_progress);
        alert.setView(alert.findViewById(R.id.rootdonlot));
        alert.setCancelable(true);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(alert.getWindow().getAttributes());     
        alert.getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT,ViewGroup.LayoutParams.WRAP_CONTENT);
        alert.getWindow().setAttributes(lp);
        alert.getWindow().setGravity(Gravity.BOTTOM);
        alert.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        alert.getWindow().getAttributes().windowAnimations = R.style.DownloadDialogAnimation;
        alert.show();

        pbogl64 = alert.findViewById(R.id.donload_progress);
        mbogl64 = alert.findViewById(R.id.embe);
        pnogl64 = alert.findViewById(R.id.persen);
        btnsogl64 = alert.findViewById(R.id.btnstartdon);
        btncogl64 = alert.findViewById(R.id.btncancel);

        if (Status.PAUSED == PRDownloader.getStatus(ogl64)) {
            btnsogl64.setText("Resume");
            btncogl64.setEnabled(true);
            long progressPercent = loadogl64.currentBytes * 100 / loadogl64.totalBytes;
            pbogl64.setProgress((int) progressPercent);
            pnogl64.setText(String.valueOf((int) progressPercent) + "%");
            mbogl64.setText(Utils.getProgressDisplayLine(loadogl64.currentBytes, loadogl64.totalBytes));
        } else 
        if (Status.RUNNING == PRDownloader.getStatus(ogl64)) {
            btnsogl64.setText("Pause");
            btncogl64.setEnabled(true);

        } 


        btnsogl64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {

                    if (Status.PAUSED == PRDownloader.getStatus(ogl64)) {
                        PRDownloader.resume(ogl64);
                        return;
                    } else 
                    if (Status.RUNNING == PRDownloader.getStatus(ogl64)) {
                        PRDownloader.pause(ogl64);
                        return;
                    }

                    pbogl64.setIndeterminate(true);



                    ogl64 = PRDownloader.download(urlOGL64,"/storage/emulated/0/","XONTWOL GLOBAL 64BIT.obb")
                        .build()
                        .setOnStartOrResumeListener(new OnStartOrResumeListener(){
                            @Override
                            public void onStartOrResume() {
                                pbogl64.setIndeterminate(false);
                                pbogl64.setEnabled(true);
                                btncogl64.setEnabled(true);
                                btnsogl64.setText("pause");

                            }
                        })
                        .setOnPauseListener(new OnPauseListener(){

                            @Override
                            public void onPause() {
                                btncogl64.setEnabled(true);
                                btnsogl64.setText("resume");
                            }
                        })
                        .setOnCancelListener(new OnCancelListener(){
                            @Override
                            public void onCancel() {
                                btnsogl64.setText("start");
                                btncogl64.setEnabled(false);
                                pbogl64.setProgress(0);
                                pnogl64.setText("0%");
                                mbogl64.setText("0mb");
                                ogl64 = 0;
                                pbogl64.setIndeterminate(false);


                            }
                        })
                        .setOnProgressListener(new OnProgressListener(){
                            @Override
                            public void onProgress(Progress p1) {
                                loadogl64 = p1;
                                long progressPercent = p1.currentBytes * 100 / p1.totalBytes;
                                pbogl64.setProgress((int) progressPercent);
                                pnogl64.setText(String.valueOf((int) progressPercent) + "%");
                                mbogl64.setText(Utils.getProgressDisplayLine(p1.currentBytes, p1.totalBytes));
                                pbogl64.setIndeterminate(false);

                            }
                        })
                        .start(new OnDownloadListener(){
                            @Override
                            public void onDownloadComplete() {
                                btnsogl64.setEnabled(false);
                                btncogl64.setEnabled(false);
                                btnsogl64.setText("start");


                            }

                            @Override
                            public void onError(Error p1) {
                                btnsogl64.setText("start");
                                btncogl64.setEnabled(false);
                                btnsogl64.setEnabled(true);
                                pbogl64.setProgress(0);
                                ogl64 = 0;
                                mbogl64.setText("0mb / 0mb");
                                pnogl64.setText("0%");

                            }
                        });
                }
            });

        btncogl64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    PRDownloader.cancel(ogl64);
                }
            });
    }

    void showdownogl32(){
        alert = new AlertDialog.Builder(getActivity()).create();
        alert.setContentView(R.layout.donload_progress);
        alert.setView(alert.findViewById(R.id.rootdonlot));
        alert.setCancelable(true);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(alert.getWindow().getAttributes());     
        alert.getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT,ViewGroup.LayoutParams.WRAP_CONTENT);
        alert.getWindow().setAttributes(lp);
        alert.getWindow().setGravity(Gravity.BOTTOM);
        alert.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        alert.getWindow().getAttributes().windowAnimations = R.style.DownloadDialogAnimation;
        alert.show();

        pbogl32 = alert.findViewById(R.id.donload_progress);
        mbogl32 = alert.findViewById(R.id.embe);
        pnogl32 = alert.findViewById(R.id.persen);
        btnsogl32 = alert.findViewById(R.id.btnstartdon);
        btncogl32 = alert.findViewById(R.id.btncancel);

        if (Status.PAUSED == PRDownloader.getStatus(ogl32)) {
            btnsogl32.setText("Resume");
            btncogl32.setEnabled(true);
            long progressPercent = loadogl32.currentBytes * 100 / loadogl32.totalBytes;
            pbogl32.setProgress((int) progressPercent);
            pnogl32.setText(String.valueOf((int) progressPercent) + "%");
            mbogl32.setText(Utils.getProgressDisplayLine(loadogl32.currentBytes, loadogl32.totalBytes));
        } else 
        if (Status.RUNNING == PRDownloader.getStatus(ogl32)) {
            btnsogl32.setText("Pause");
            btncogl32.setEnabled(true);

        } 


        btnsogl32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {

                    if (Status.PAUSED == PRDownloader.getStatus(ogl32)) {
                        PRDownloader.resume(ogl32);
                        return;
                    } else 
                    if (Status.RUNNING == PRDownloader.getStatus(ogl32)) {
                        PRDownloader.pause(ogl32);
                        return;
                    }

                    pbogl32.setIndeterminate(true);



                    ogl32 = PRDownloader.download(urlOGL32,"/storage/emulated/0/","XONTWOL GLOBAL 32BIT.obb")
                        .build()
                        .setOnStartOrResumeListener(new OnStartOrResumeListener(){
                            @Override
                            public void onStartOrResume() {
                                pbogl32.setIndeterminate(false);
                                pbogl32.setEnabled(true);
                                btncogl32.setEnabled(true);
                                btnsogl32.setText("pause");

                            }
                        })
                        .setOnPauseListener(new OnPauseListener(){

                            @Override
                            public void onPause() {
                                btncogl32.setEnabled(true);
                                btnsogl32.setText("resume");
                            }
                        })
                        .setOnCancelListener(new OnCancelListener(){
                            @Override
                            public void onCancel() {
                                btnsogl32.setText("start");
                                btncogl32.setEnabled(false);
                                pbogl32.setProgress(0);
                                pnogl32.setText("0%");
                                mbogl32.setText("0mb");
                                ogl32 = 0;
                                pbogl32.setIndeterminate(false);


                            }
                        })
                        .setOnProgressListener(new OnProgressListener(){
                            @Override
                            public void onProgress(Progress p1) {
                                loadogl32 = p1;
                                long progressPercent = p1.currentBytes * 100 / p1.totalBytes;
                                pbogl32.setProgress((int) progressPercent);
                                pnogl32.setText(String.valueOf((int) progressPercent) + "%");
                                mbogl32.setText(Utils.getProgressDisplayLine(p1.currentBytes, p1.totalBytes));
                                pbogl32.setIndeterminate(false);

                            }
                        })
                        .start(new OnDownloadListener(){
                            @Override
                            public void onDownloadComplete() {
                                btnsogl32.setEnabled(false);
                                btncogl32.setEnabled(false);
                                btnsogl32.setText("start");


                            }

                            @Override
                            public void onError(Error p1) {
                                btnsogl32.setText("start");
                                btncogl32.setEnabled(false);
                                btnsogl32.setEnabled(true);
                                pbogl32.setProgress(0);
                                ogl32 = 0;
                                mbogl32.setText("0mb / 0mb");
                                pnogl32.setText("0%");

                            }
                        });
                }
            });

        btncogl32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    PRDownloader.cancel(ogl32);
                }
            });
    }

    void showdownagl32(){
        alert = new AlertDialog.Builder(getActivity()).create();
        alert.setContentView(R.layout.donload_progress);
        alert.setView(alert.findViewById(R.id.rootdonlot));
        alert.setCancelable(true);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(alert.getWindow().getAttributes());     
        alert.getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT,ViewGroup.LayoutParams.WRAP_CONTENT);
        alert.getWindow().setAttributes(lp);
        alert.getWindow().setGravity(Gravity.BOTTOM);
        alert.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        alert.getWindow().getAttributes().windowAnimations = R.style.DownloadDialogAnimation;
        alert.show();

        pbagl32 = alert.findViewById(R.id.donload_progress);
        mbagl32 = alert.findViewById(R.id.embe);
        pnagl32 = alert.findViewById(R.id.persen);
        btnsagl32 = alert.findViewById(R.id.btnstartdon);
        btncagl32 = alert.findViewById(R.id.btncancel);

        if (Status.PAUSED == PRDownloader.getStatus(agl32)) {
            btnsagl32.setText("Resume");
            btncagl32.setEnabled(true);
            long progressPercent = loadagl32.currentBytes * 100 / loadagl32.totalBytes;
            pbagl32.setProgress((int) progressPercent);
            pnagl32.setText(String.valueOf((int) progressPercent) + "%");
            mbagl32.setText(Utils.getProgressDisplayLine(loadagl32.currentBytes, loadagl32.totalBytes));
        } else 
        if (Status.RUNNING == PRDownloader.getStatus(agl32)) {
            btnsagl32.setText("Pause");
            btncagl32.setEnabled(true);

        } 


        btnsagl32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {

                    if (Status.PAUSED == PRDownloader.getStatus(agl32)) {
                        PRDownloader.resume(agl32);
                        return;
                    } else 
                    if (Status.RUNNING == PRDownloader.getStatus(agl32)) {
                        PRDownloader.pause(agl32);
                        return;
                    }

                    pbagl32.setIndeterminate(true);



                    agl32 = PRDownloader.download(urlAGL32,"/storage/emulated/0/","XONTWOL GLOBAL 32BIT.apk")
                        .build()
                        .setOnStartOrResumeListener(new OnStartOrResumeListener(){
                            @Override
                            public void onStartOrResume() {
                                pbagl32.setIndeterminate(false);
                                pbagl32.setEnabled(true);
                                btncagl32.setEnabled(true);
                                btnsagl32.setText("pause");

                            }
                        })
                        .setOnPauseListener(new OnPauseListener(){

                            @Override
                            public void onPause() {
                                btncagl32.setEnabled(true);
                                btnsagl32.setText("resume");
                            }
                        })
                        .setOnCancelListener(new OnCancelListener(){
                            @Override
                            public void onCancel() {
                                btnsagl32.setText("start");
                                btncagl32.setEnabled(false);
                                pbagl32.setProgress(0);
                                pnagl32.setText("0%");
                                mbagl32.setText("0mb");
                                agl32 = 0;
                                pbagl32.setIndeterminate(false);


                            }
                        })
                        .setOnProgressListener(new OnProgressListener(){
                            @Override
                            public void onProgress(Progress p1) {
                                loadagl32 = p1;
                                long progressPercent = p1.currentBytes * 100 / p1.totalBytes;
                                pbagl32.setProgress((int) progressPercent);
                                pnagl32.setText(String.valueOf((int) progressPercent) + "%");
                                mbagl32.setText(Utils.getProgressDisplayLine(p1.currentBytes, p1.totalBytes));
                                pbagl32.setIndeterminate(false);

                            }
                        })
                        .start(new OnDownloadListener(){
                            @Override
                            public void onDownloadComplete() {
                                btnsagl32.setEnabled(false);
                                btncagl32.setEnabled(false);
                                btnsagl32.setText("start");


                            }

                            @Override
                            public void onError(Error p1) {
                                btnsagl32.setText("start");
                                btncagl32.setEnabled(false);
                                btnsagl32.setEnabled(true);
                                pbagl32.setProgress(0);
                                agl32 = 0;
                                mbagl32.setText("0mb / 0mb");
                                pnagl32.setText("0%");

                            }
                        });
                }
            });

        btncagl32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    PRDownloader.cancel(agl32);
                }
            });
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    void showdownakr64(){
        alert = new AlertDialog.Builder(getActivity()).create();
        alert.setContentView(R.layout.donload_progress);
        alert.setView(alert.findViewById(R.id.rootdonlot));
        alert.setCancelable(true);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(alert.getWindow().getAttributes());     
        alert.getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT,ViewGroup.LayoutParams.WRAP_CONTENT);
        alert.getWindow().setAttributes(lp);
        alert.getWindow().setGravity(Gravity.BOTTOM);
        alert.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        alert.getWindow().getAttributes().windowAnimations = R.style.DownloadDialogAnimation;
        alert.show();

        pbakr64 = alert.findViewById(R.id.donload_progress);
        mbakr64 = alert.findViewById(R.id.embe);
        pnakr64 = alert.findViewById(R.id.persen);
        btnsakr64 = alert.findViewById(R.id.btnstartdon);
        btncakr64 = alert.findViewById(R.id.btncancel);

        if (Status.PAUSED == PRDownloader.getStatus(akr64)) {
            btnsakr64.setText("Resume");
            btncakr64.setEnabled(true);
            long progressPercent = loadakr64.currentBytes * 100 / loadakr64.totalBytes;
            pbakr64.setProgress((int) progressPercent);
            pnakr64.setText(String.valueOf((int) progressPercent) + "%");
            mbakr64.setText(Utils.getProgressDisplayLine(loadakr64.currentBytes, loadakr64.totalBytes));
        } else 
        if (Status.RUNNING == PRDownloader.getStatus(akr64)) {
            btnsakr64.setText("Pause");
            btncakr64.setEnabled(true);

        } 


        btnsakr64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {

                    if (Status.PAUSED == PRDownloader.getStatus(akr64)) {
                        PRDownloader.resume(akr64);
                        return;
                    } else 
                    if (Status.RUNNING == PRDownloader.getStatus(akr64)) {
                        PRDownloader.pause(akr64);
                        return;
                    }

                    pbakr64.setIndeterminate(true);



                    akr64 = PRDownloader.download(urlAKR64,"/storage/emulated/0/","XONTWOL KOREA 64BIT.apk")
                        .build()
                        .setOnStartOrResumeListener(new OnStartOrResumeListener(){
                            @Override
                            public void onStartOrResume() {
                                pbakr64.setIndeterminate(false);
                                pbakr64.setEnabled(true);
                                btncakr64.setEnabled(true);
                                btnsakr64.setText("pause");

                            }
                        })
                        .setOnPauseListener(new OnPauseListener(){

                            @Override
                            public void onPause() {
                                btncakr64.setEnabled(true);
                                btnsakr64.setText("resume");
                            }
                        })
                        .setOnCancelListener(new OnCancelListener(){
                            @Override
                            public void onCancel() {
                                btnsakr64.setText("start");
                                btncakr64.setEnabled(false);
                                pbakr64.setProgress(0);
                                pnakr64.setText("0%");
                                mbakr64.setText("0mb");
                                akr64 = 0;
                                pbakr64.setIndeterminate(false);


                            }
                        })
                        .setOnProgressListener(new OnProgressListener(){
                            @Override
                            public void onProgress(Progress p1) {
                                loadakr64 = p1;
                                long progressPercent = p1.currentBytes * 100 / p1.totalBytes;
                                pbakr64.setProgress((int) progressPercent);
                                pnakr64.setText(String.valueOf((int) progressPercent) + "%");
                                mbakr64.setText(Utils.getProgressDisplayLine(p1.currentBytes, p1.totalBytes));
                                pbakr64.setIndeterminate(false);

                            }
                        })
                        .start(new OnDownloadListener(){
                            @Override
                            public void onDownloadComplete() {
                                btnsakr64.setEnabled(false);
                                btncakr64.setEnabled(false);
                                btnsakr64.setText("start");


                            }

                            @Override
                            public void onError(Error p1) {
                                btnsakr64.setText("start");
                                btncakr64.setEnabled(false);
                                btnsakr64.setEnabled(true);
                                pbakr64.setProgress(0);
                                akr64 = 0;
                                mbakr64.setText("0mb / 0mb");
                                pnakr64.setText("0%");

                            }
                        });
                }
            });

        btncakr64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    PRDownloader.cancel(akr64);
                }
            });
    }

    void showdownokr64(){
        alert = new AlertDialog.Builder(getActivity()).create();
        alert.setContentView(R.layout.donload_progress);
        alert.setView(alert.findViewById(R.id.rootdonlot));
        alert.setCancelable(true);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(alert.getWindow().getAttributes());     
        alert.getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT,ViewGroup.LayoutParams.WRAP_CONTENT);
        alert.getWindow().setAttributes(lp);
        alert.getWindow().setGravity(Gravity.BOTTOM);
        alert.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        alert.getWindow().getAttributes().windowAnimations = R.style.DownloadDialogAnimation;
        alert.show();

        pbokr64 = alert.findViewById(R.id.donload_progress);
        mbokr64 = alert.findViewById(R.id.embe);
        pnokr64 = alert.findViewById(R.id.persen);
        btnsokr64 = alert.findViewById(R.id.btnstartdon);
        btncokr64 = alert.findViewById(R.id.btncancel);

        if (Status.PAUSED == PRDownloader.getStatus(okr64)) {
            btnsokr64.setText("Resume");
            btncokr64.setEnabled(true);
            long progressPercent = loadokr64.currentBytes * 100 / loadokr64.totalBytes;
            pbokr64.setProgress((int) progressPercent);
            pnokr64.setText(String.valueOf((int) progressPercent) + "%");
            mbokr64.setText(Utils.getProgressDisplayLine(loadokr64.currentBytes, loadokr64.totalBytes));
        } else 
        if (Status.RUNNING == PRDownloader.getStatus(okr64)) {
            btnsokr64.setText("Pause");
            btncokr64.setEnabled(true);

        } 


        btnsokr64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {

                    if (Status.PAUSED == PRDownloader.getStatus(okr64)) {
                        PRDownloader.resume(okr64);
                        return;
                    } else 
                    if (Status.RUNNING == PRDownloader.getStatus(okr64)) {
                        PRDownloader.pause(okr64);
                        return;
                    }

                    pbokr64.setIndeterminate(true);



                    okr64 = PRDownloader.download(urlOKR64,"/storage/emulated/0/","XONTWOL KOREA 64BIT.obb")
                        .build()
                        .setOnStartOrResumeListener(new OnStartOrResumeListener(){
                            @Override
                            public void onStartOrResume() {
                                pbokr64.setIndeterminate(false);
                                pbokr64.setEnabled(true);
                                btncokr64.setEnabled(true);
                                btnsokr64.setText("pause");

                            }
                        })
                        .setOnPauseListener(new OnPauseListener(){

                            @Override
                            public void onPause() {
                                btncokr64.setEnabled(true);
                                btnsokr64.setText("resume");
                            }
                        })
                        .setOnCancelListener(new OnCancelListener(){
                            @Override
                            public void onCancel() {
                                btnsokr64.setText("start");
                                btncokr64.setEnabled(false);
                                pbokr64.setProgress(0);
                                pnokr64.setText("0%");
                                mbokr64.setText("0mb");
                                okr64 = 0;
                                pbokr64.setIndeterminate(false);


                            }
                        })
                        .setOnProgressListener(new OnProgressListener(){
                            @Override
                            public void onProgress(Progress p1) {
                                loadokr64 = p1;
                                long progressPercent = p1.currentBytes * 100 / p1.totalBytes;
                                pbokr64.setProgress((int) progressPercent);
                                pnokr64.setText(String.valueOf((int) progressPercent) + "%");
                                mbokr64.setText(Utils.getProgressDisplayLine(p1.currentBytes, p1.totalBytes));
                                pbokr64.setIndeterminate(false);

                            }
                        })
                        .start(new OnDownloadListener(){
                            @Override
                            public void onDownloadComplete() {
                                btnsokr64.setEnabled(false);
                                btncokr64.setEnabled(false);
                                btnsokr64.setText("start");


                            }

                            @Override
                            public void onError(Error p1) {
                                btnsokr64.setText("start");
                                btncokr64.setEnabled(false);
                                btnsokr64.setEnabled(true);
                                pbokr64.setProgress(0);
                                okr64 = 0;
                                mbokr64.setText("0mb / 0mb");
                                pnokr64.setText("0%");

                            }
                        });
                }
            });

        btncokr64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    PRDownloader.cancel(okr64);
                }
            });
    }

    void showdownokr32(){
        alert = new AlertDialog.Builder(getActivity()).create();
        alert.setContentView(R.layout.donload_progress);
        alert.setView(alert.findViewById(R.id.rootdonlot));
        alert.setCancelable(true);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(alert.getWindow().getAttributes());     
        alert.getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT,ViewGroup.LayoutParams.WRAP_CONTENT);
        alert.getWindow().setAttributes(lp);
        alert.getWindow().setGravity(Gravity.BOTTOM);
        alert.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        alert.getWindow().getAttributes().windowAnimations = R.style.DownloadDialogAnimation;
        alert.show();

        pbokr32 = alert.findViewById(R.id.donload_progress);
        mbokr32 = alert.findViewById(R.id.embe);
        pnokr32 = alert.findViewById(R.id.persen);
        btnsokr32 = alert.findViewById(R.id.btnstartdon);
        btncokr32 = alert.findViewById(R.id.btncancel);

        if (Status.PAUSED == PRDownloader.getStatus(okr32)) {
            btnsokr32.setText("Resume");
            btncokr32.setEnabled(true);
            long progressPercent = loadokr32.currentBytes * 100 / loadokr32.totalBytes;
            pbokr32.setProgress((int) progressPercent);
            pnokr32.setText(String.valueOf((int) progressPercent) + "%");
            mbokr32.setText(Utils.getProgressDisplayLine(loadokr32.currentBytes, loadokr32.totalBytes));
        } else 
        if (Status.RUNNING == PRDownloader.getStatus(okr32)) {
            btnsokr32.setText("Pause");
            btncokr32.setEnabled(true);

        } 


        btnsokr32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {

                    if (Status.PAUSED == PRDownloader.getStatus(okr32)) {
                        PRDownloader.resume(okr32);
                        return;
                    } else 
                    if (Status.RUNNING == PRDownloader.getStatus(okr32)) {
                        PRDownloader.pause(okr32);
                        return;
                    }

                    pbokr32.setIndeterminate(true);



                    okr32 = PRDownloader.download(urlOKR32,"/storage/emulated/0/","XONTWOL KOREA 32BIT.obb")
                        .build()
                        .setOnStartOrResumeListener(new OnStartOrResumeListener(){
                            @Override
                            public void onStartOrResume() {
                                pbokr32.setIndeterminate(false);
                                pbokr32.setEnabled(true);
                                btncokr32.setEnabled(true);
                                btnsokr32.setText("pause");

                            }
                        })
                        .setOnPauseListener(new OnPauseListener(){

                            @Override
                            public void onPause() {
                                btncokr32.setEnabled(true);
                                btnsokr32.setText("resume");
                            }
                        })
                        .setOnCancelListener(new OnCancelListener(){
                            @Override
                            public void onCancel() {
                                btnsokr32.setText("start");
                                btncokr32.setEnabled(false);
                                pbokr32.setProgress(0);
                                pnokr32.setText("0%");
                                mbokr32.setText("0mb");
                                okr32 = 0;
                                pbokr32.setIndeterminate(false);


                            }
                        })
                        .setOnProgressListener(new OnProgressListener(){
                            @Override
                            public void onProgress(Progress p1) {
                                loadokr32 = p1;
                                long progressPercent = p1.currentBytes * 100 / p1.totalBytes;
                                pbokr32.setProgress((int) progressPercent);
                                pnokr32.setText(String.valueOf((int) progressPercent) + "%");
                                mbokr32.setText(Utils.getProgressDisplayLine(p1.currentBytes, p1.totalBytes));
                                pbokr32.setIndeterminate(false);

                            }
                        })
                        .start(new OnDownloadListener(){
                            @Override
                            public void onDownloadComplete() {
                                btnsokr32.setEnabled(false);
                                btncokr32.setEnabled(false);
                                btnsokr32.setText("start");


                            }

                            @Override
                            public void onError(Error p1) {
                                btnsokr32.setText("start");
                                btncokr32.setEnabled(false);
                                btnsokr32.setEnabled(true);
                                pbokr32.setProgress(0);
                                okr32 = 0;
                                mbokr32.setText("0mb / 0mb");
                                pnokr32.setText("0%");

                            }
                        });
                }
            });

        btncokr32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    PRDownloader.cancel(okr32);
                }
            });
    }

    void showdownakr32(){
        alert = new AlertDialog.Builder(getActivity()).create();
        alert.setContentView(R.layout.donload_progress);
        alert.setView(alert.findViewById(R.id.rootdonlot));
        alert.setCancelable(true);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(alert.getWindow().getAttributes());     
        alert.getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT,ViewGroup.LayoutParams.WRAP_CONTENT);
        alert.getWindow().setAttributes(lp);
        alert.getWindow().setGravity(Gravity.BOTTOM);
        alert.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        alert.getWindow().getAttributes().windowAnimations = R.style.DownloadDialogAnimation;
        alert.show();

        pbakr32 = alert.findViewById(R.id.donload_progress);
        mbakr32 = alert.findViewById(R.id.embe);
        pnakr32 = alert.findViewById(R.id.persen);
        btnsakr32 = alert.findViewById(R.id.btnstartdon);
        btncakr32 = alert.findViewById(R.id.btncancel);

        if (Status.PAUSED == PRDownloader.getStatus(akr32)) {
            btnsakr32.setText("Resume");
            btncakr32.setEnabled(true);
            long progressPercent = loadakr32.currentBytes * 100 / loadakr32.totalBytes;
            pbakr32.setProgress((int) progressPercent);
            pnakr32.setText(String.valueOf((int) progressPercent) + "%");
            mbakr32.setText(Utils.getProgressDisplayLine(loadakr32.currentBytes, loadakr32.totalBytes));
        } else 
        if (Status.RUNNING == PRDownloader.getStatus(akr32)) {
            btnsakr32.setText("Pause");
            btncakr32.setEnabled(true);

        } 


        btnsakr32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {

                    if (Status.PAUSED == PRDownloader.getStatus(akr32)) {
                        PRDownloader.resume(akr32);
                        return;
                    } else 
                    if (Status.RUNNING == PRDownloader.getStatus(akr32)) {
                        PRDownloader.pause(akr32);
                        return;
                    }

                    pbakr32.setIndeterminate(true);



                    akr32 = PRDownloader.download(urlAKR32,"/storage/emulated/0/","XONTWOL KOREA 32BIT.apk")
                        .build()
                        .setOnStartOrResumeListener(new OnStartOrResumeListener(){
                            @Override
                            public void onStartOrResume() {
                                pbakr32.setIndeterminate(false);
                                pbakr32.setEnabled(true);
                                btncakr32.setEnabled(true);
                                btnsakr32.setText("pause");

                            }
                        })
                        .setOnPauseListener(new OnPauseListener(){

                            @Override
                            public void onPause() {
                                btncakr32.setEnabled(true);
                                btnsakr32.setText("resume");
                            }
                        })
                        .setOnCancelListener(new OnCancelListener(){
                            @Override
                            public void onCancel() {
                                btnsakr32.setText("start");
                                btncakr32.setEnabled(false);
                                pbakr32.setProgress(0);
                                pnakr32.setText("0%");
                                mbakr32.setText("0mb");
                                akr32 = 0;
                                pbakr32.setIndeterminate(false);


                            }
                        })
                        .setOnProgressListener(new OnProgressListener(){
                            @Override
                            public void onProgress(Progress p1) {
                                loadakr32 = p1;
                                long progressPercent = p1.currentBytes * 100 / p1.totalBytes;
                                pbakr32.setProgress((int) progressPercent);
                                pnakr32.setText(String.valueOf((int) progressPercent) + "%");
                                mbakr32.setText(Utils.getProgressDisplayLine(p1.currentBytes, p1.totalBytes));
                                pbakr32.setIndeterminate(false);

                            }
                        })
                        .start(new OnDownloadListener(){
                            @Override
                            public void onDownloadComplete() {
                                btnsakr32.setEnabled(false);
                                btncakr32.setEnabled(false);
                                btnsakr32.setText("start");


                            }

                            @Override
                            public void onError(Error p1) {
                                btnsakr32.setText("start");
                                btncakr32.setEnabled(false);
                                btnsakr32.setEnabled(true);
                                pbakr32.setProgress(0);
                                akr32 = 0;
                                mbakr32.setText("0mb / 0mb");
                                pnakr32.setText("0%");

                            }
                        });
                }
            });

        btncakr32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    PRDownloader.cancel(akr32);
                }
            });
    }




    
    
    
    
    void showdownavn64(){
        alert = new AlertDialog.Builder(getActivity()).create();
        alert.setContentView(R.layout.donload_progress);
        alert.setView(alert.findViewById(R.id.rootdonlot));
        alert.setCancelable(true);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(alert.getWindow().getAttributes());     
        alert.getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT,ViewGroup.LayoutParams.WRAP_CONTENT);
        alert.getWindow().setAttributes(lp);
        alert.getWindow().setGravity(Gravity.BOTTOM);
        alert.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        alert.getWindow().getAttributes().windowAnimations = R.style.DownloadDialogAnimation;
        alert.show();

        pbavn64 = alert.findViewById(R.id.donload_progress);
        mbavn64 = alert.findViewById(R.id.embe);
        pnavn64 = alert.findViewById(R.id.persen);
        btnsavn64 = alert.findViewById(R.id.btnstartdon);
        btncavn64 = alert.findViewById(R.id.btncancel);

        if (Status.PAUSED == PRDownloader.getStatus(avn64)) {
            btnsavn64.setText("Resume");
            btncavn64.setEnabled(true);
            long progressPercent = loadavn64.currentBytes * 100 / loadavn64.totalBytes;
            pbavn64.setProgress((int) progressPercent);
            pnavn64.setText(String.valueOf((int) progressPercent) + "%");
            mbavn64.setText(Utils.getProgressDisplayLine(loadavn64.currentBytes, loadavn64.totalBytes));
        } else 
        if (Status.RUNNING == PRDownloader.getStatus(avn64)) {
            btnsavn64.setText("Pause");
            btncavn64.setEnabled(true);

        } 


        btnsavn64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {

                    if (Status.PAUSED == PRDownloader.getStatus(avn64)) {
                        PRDownloader.resume(avn64);
                        return;
                    } else 
                    if (Status.RUNNING == PRDownloader.getStatus(avn64)) {
                        PRDownloader.pause(avn64);
                        return;
                    }

                    pbavn64.setIndeterminate(true);



                    avn64 = PRDownloader.download(urlAVN64,"/storage/emulated/0/","XONTWOL VIETNAM 64BIT.apk")
                        .build()
                        .setOnStartOrResumeListener(new OnStartOrResumeListener(){
                            @Override
                            public void onStartOrResume() {
                                pbavn64.setIndeterminate(false);
                                pbavn64.setEnabled(true);
                                btncavn64.setEnabled(true);
                                btnsavn64.setText("pause");

                            }
                        })
                        .setOnPauseListener(new OnPauseListener(){

                            @Override
                            public void onPause() {
                                btncavn64.setEnabled(true);
                                btnsavn64.setText("resume");
                            }
                        })
                        .setOnCancelListener(new OnCancelListener(){
                            @Override
                            public void onCancel() {
                                btnsavn64.setText("start");
                                btncavn64.setEnabled(false);
                                pbavn64.setProgress(0);
                                pnavn64.setText("0%");
                                mbavn64.setText("0mb");
                                avn64 = 0;
                                pbavn64.setIndeterminate(false);


                            }
                        })
                        .setOnProgressListener(new OnProgressListener(){
                            @Override
                            public void onProgress(Progress p1) {
                                loadavn64 = p1;
                                long progressPercent = p1.currentBytes * 100 / p1.totalBytes;
                                pbavn64.setProgress((int) progressPercent);
                                pnavn64.setText(String.valueOf((int) progressPercent) + "%");
                                mbavn64.setText(Utils.getProgressDisplayLine(p1.currentBytes, p1.totalBytes));
                                pbavn64.setIndeterminate(false);

                            }
                        })
                        .start(new OnDownloadListener(){
                            @Override
                            public void onDownloadComplete() {
                                btnsavn64.setEnabled(false);
                                btncavn64.setEnabled(false);
                                btnsavn64.setText("start");


                            }

                            @Override
                            public void onError(Error p1) {
                                btnsavn64.setText("start");
                                btncavn64.setEnabled(false);
                                btnsavn64.setEnabled(true);
                                pbavn64.setProgress(0);
                                avn64 = 0;
                                mbavn64.setText("0mb / 0mb");
                                pnavn64.setText("0%");

                            }
                        });
                }
            });

        btncavn64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    PRDownloader.cancel(avn64);
                }
            });
    }

    void showdownovn64(){
        alert = new AlertDialog.Builder(getActivity()).create();
        alert.setContentView(R.layout.donload_progress);
        alert.setView(alert.findViewById(R.id.rootdonlot));
        alert.setCancelable(true);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(alert.getWindow().getAttributes());     
        alert.getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT,ViewGroup.LayoutParams.WRAP_CONTENT);
        alert.getWindow().setAttributes(lp);
        alert.getWindow().setGravity(Gravity.BOTTOM);
        alert.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        alert.getWindow().getAttributes().windowAnimations = R.style.DownloadDialogAnimation;
        alert.show();

        pbovn64 = alert.findViewById(R.id.donload_progress);
        mbovn64 = alert.findViewById(R.id.embe);
        pnovn64 = alert.findViewById(R.id.persen);
        btnsovn64 = alert.findViewById(R.id.btnstartdon);
        btncovn64 = alert.findViewById(R.id.btncancel);

        if (Status.PAUSED == PRDownloader.getStatus(ovn64)) {
            btnsovn64.setText("Resume");
            btncovn64.setEnabled(true);
            long progressPercent = loadovn64.currentBytes * 100 / loadovn64.totalBytes;
            pbovn64.setProgress((int) progressPercent);
            pnovn64.setText(String.valueOf((int) progressPercent) + "%");
            mbovn64.setText(Utils.getProgressDisplayLine(loadovn64.currentBytes, loadovn64.totalBytes));
        } else 
        if (Status.RUNNING == PRDownloader.getStatus(ovn64)) {
            btnsovn64.setText("Pause");
            btncovn64.setEnabled(true);

        } 


        btnsovn64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {

                    if (Status.PAUSED == PRDownloader.getStatus(ovn64)) {
                        PRDownloader.resume(ovn64);
                        return;
                    } else 
                    if (Status.RUNNING == PRDownloader.getStatus(ovn64)) {
                        PRDownloader.pause(ovn64);
                        return;
                    }

                    pbovn64.setIndeterminate(true);



                    ovn64 = PRDownloader.download(urlOVN64,"/storage/emulated/0/","XONTWOL VIETNAM 64BIT.obb")
                        .build()
                        .setOnStartOrResumeListener(new OnStartOrResumeListener(){
                            @Override
                            public void onStartOrResume() {
                                pbovn64.setIndeterminate(false);
                                pbovn64.setEnabled(true);
                                btncovn64.setEnabled(true);
                                btnsovn64.setText("pause");

                            }
                        })
                        .setOnPauseListener(new OnPauseListener(){

                            @Override
                            public void onPause() {
                                btncovn64.setEnabled(true);
                                btnsovn64.setText("resume");
                            }
                        })
                        .setOnCancelListener(new OnCancelListener(){
                            @Override
                            public void onCancel() {
                                btnsovn64.setText("start");
                                btncovn64.setEnabled(false);
                                pbovn64.setProgress(0);
                                pnovn64.setText("0%");
                                mbovn64.setText("0mb");
                                ovn64 = 0;
                                pbovn64.setIndeterminate(false);


                            }
                        })
                        .setOnProgressListener(new OnProgressListener(){
                            @Override
                            public void onProgress(Progress p1) {
                                loadovn64 = p1;
                                long progressPercent = p1.currentBytes * 100 / p1.totalBytes;
                                pbovn64.setProgress((int) progressPercent);
                                pnovn64.setText(String.valueOf((int) progressPercent) + "%");
                                mbovn64.setText(Utils.getProgressDisplayLine(p1.currentBytes, p1.totalBytes));
                                pbovn64.setIndeterminate(false);

                            }
                        })
                        .start(new OnDownloadListener(){
                            @Override
                            public void onDownloadComplete() {
                                btnsovn64.setEnabled(false);
                                btncovn64.setEnabled(false);
                                btnsovn64.setText("start");


                            }

                            @Override
                            public void onError(Error p1) {
                                btnsovn64.setText("start");
                                btncovn64.setEnabled(false);
                                btnsovn64.setEnabled(true);
                                pbovn64.setProgress(0);
                                ovn64 = 0;
                                mbovn64.setText("0mb / 0mb");
                                pnovn64.setText("0%");

                            }
                        });
                }
            });

        btncovn64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    PRDownloader.cancel(ovn64);
                }
            });
    }

    void showdownovn32(){
        alert = new AlertDialog.Builder(getActivity()).create();
        alert.setContentView(R.layout.donload_progress);
        alert.setView(alert.findViewById(R.id.rootdonlot));
        alert.setCancelable(true);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(alert.getWindow().getAttributes());     
        alert.getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT,ViewGroup.LayoutParams.WRAP_CONTENT);
        alert.getWindow().setAttributes(lp);
        alert.getWindow().setGravity(Gravity.BOTTOM);
        alert.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        alert.getWindow().getAttributes().windowAnimations = R.style.DownloadDialogAnimation;
        alert.show();

        pbovn32 = alert.findViewById(R.id.donload_progress);
        mbovn32 = alert.findViewById(R.id.embe);
        pnovn32 = alert.findViewById(R.id.persen);
        btnsovn32 = alert.findViewById(R.id.btnstartdon);
        btncovn32 = alert.findViewById(R.id.btncancel);

        if (Status.PAUSED == PRDownloader.getStatus(ovn32)) {
            btnsovn32.setText("Resume");
            btncovn32.setEnabled(true);
            long progressPercent = loadovn32.currentBytes * 100 / loadovn32.totalBytes;
            pbovn32.setProgress((int) progressPercent);
            pnovn32.setText(String.valueOf((int) progressPercent) + "%");
            mbovn32.setText(Utils.getProgressDisplayLine(loadovn32.currentBytes, loadovn32.totalBytes));
        } else 
        if (Status.RUNNING == PRDownloader.getStatus(ovn32)) {
            btnsovn32.setText("Pause");
            btncovn32.setEnabled(true);

        } 


        btnsovn32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {

                    if (Status.PAUSED == PRDownloader.getStatus(ovn32)) {
                        PRDownloader.resume(ovn32);
                        return;
                    } else 
                    if (Status.RUNNING == PRDownloader.getStatus(ovn32)) {
                        PRDownloader.pause(ovn32);
                        return;
                    }

                    pbovn32.setIndeterminate(true);



                    ovn32 = PRDownloader.download(urlOVN32,"/storage/emulated/0/","XONTWOL VIETNAM 32BIT.obb")
                        .build()
                        .setOnStartOrResumeListener(new OnStartOrResumeListener(){
                            @Override
                            public void onStartOrResume() {
                                pbovn32.setIndeterminate(false);
                                pbovn32.setEnabled(true);
                                btncovn32.setEnabled(true);
                                btnsovn32.setText("pause");

                            }
                        })
                        .setOnPauseListener(new OnPauseListener(){

                            @Override
                            public void onPause() {
                                btncovn32.setEnabled(true);
                                btnsovn32.setText("resume");
                            }
                        })
                        .setOnCancelListener(new OnCancelListener(){
                            @Override
                            public void onCancel() {
                                btnsovn32.setText("start");
                                btncovn32.setEnabled(false);
                                pbovn32.setProgress(0);
                                pnovn32.setText("0%");
                                mbovn32.setText("0mb");
                                ovn32 = 0;
                                pbovn32.setIndeterminate(false);


                            }
                        })
                        .setOnProgressListener(new OnProgressListener(){
                            @Override
                            public void onProgress(Progress p1) {
                                loadovn32 = p1;
                                long progressPercent = p1.currentBytes * 100 / p1.totalBytes;
                                pbovn32.setProgress((int) progressPercent);
                                pnovn32.setText(String.valueOf((int) progressPercent) + "%");
                                mbovn32.setText(Utils.getProgressDisplayLine(p1.currentBytes, p1.totalBytes));
                                pbovn32.setIndeterminate(false);

                            }
                        })
                        .start(new OnDownloadListener(){
                            @Override
                            public void onDownloadComplete() {
                                btnsovn32.setEnabled(false);
                                btncovn32.setEnabled(false);
                                btnsovn32.setText("start");


                            }

                            @Override
                            public void onError(Error p1) {
                                btnsovn32.setText("start");
                                btncovn32.setEnabled(false);
                                btnsovn32.setEnabled(true);
                                pbovn32.setProgress(0);
                                ovn32 = 0;
                                mbovn32.setText("0mb / 0mb");
                                pnovn32.setText("0%");

                            }
                        });
                }
            });

        btncovn32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    PRDownloader.cancel(ovn32);
                }
            });
    }

    void showdownavn32(){
        alert = new AlertDialog.Builder(getActivity()).create();
        alert.setContentView(R.layout.donload_progress);
        alert.setView(alert.findViewById(R.id.rootdonlot));
        alert.setCancelable(true);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(alert.getWindow().getAttributes());     
        alert.getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT,ViewGroup.LayoutParams.WRAP_CONTENT);
        alert.getWindow().setAttributes(lp);
        alert.getWindow().setGravity(Gravity.BOTTOM);
        alert.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        alert.getWindow().getAttributes().windowAnimations = R.style.DownloadDialogAnimation;
        alert.show();

        pbavn32 = alert.findViewById(R.id.donload_progress);
        mbavn32 = alert.findViewById(R.id.embe);
        pnavn32 = alert.findViewById(R.id.persen);
        btnsavn32 = alert.findViewById(R.id.btnstartdon);
        btncavn32 = alert.findViewById(R.id.btncancel);

        if (Status.PAUSED == PRDownloader.getStatus(avn32)) {
            btnsavn32.setText("Resume");
            btncavn32.setEnabled(true);
            long progressPercent = loadavn32.currentBytes * 100 / loadavn32.totalBytes;
            pbavn32.setProgress((int) progressPercent);
            pnavn32.setText(String.valueOf((int) progressPercent) + "%");
            mbavn32.setText(Utils.getProgressDisplayLine(loadavn32.currentBytes, loadavn32.totalBytes));
        } else 
        if (Status.RUNNING == PRDownloader.getStatus(avn32)) {
            btnsavn32.setText("Pause");
            btncavn32.setEnabled(true);

        } 


        btnsavn32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {

                    if (Status.PAUSED == PRDownloader.getStatus(avn32)) {
                        PRDownloader.resume(avn32);
                        return;
                    } else 
                    if (Status.RUNNING == PRDownloader.getStatus(avn32)) {
                        PRDownloader.pause(avn32);
                        return;
                    }

                    pbavn32.setIndeterminate(true);



                    avn32 = PRDownloader.download(urlAVN32,"/storage/emulated/0/","XONTWOL VIETNAM 32BIT.apk")
                        .build()
                        .setOnStartOrResumeListener(new OnStartOrResumeListener(){
                            @Override
                            public void onStartOrResume() {
                                pbavn32.setIndeterminate(false);
                                pbavn32.setEnabled(true);
                                btncavn32.setEnabled(true);
                                btnsavn32.setText("pause");

                            }
                        })
                        .setOnPauseListener(new OnPauseListener(){

                            @Override
                            public void onPause() {
                                btncavn32.setEnabled(true);
                                btnsavn32.setText("resume");
                            }
                        })
                        .setOnCancelListener(new OnCancelListener(){
                            @Override
                            public void onCancel() {
                                btnsavn32.setText("start");
                                btncavn32.setEnabled(false);
                                pbavn32.setProgress(0);
                                pnavn32.setText("0%");
                                mbavn32.setText("0mb");
                                avn32 = 0;
                                pbavn32.setIndeterminate(false);


                            }
                        })
                        .setOnProgressListener(new OnProgressListener(){
                            @Override
                            public void onProgress(Progress p1) {
                                loadavn32 = p1;
                                long progressPercent = p1.currentBytes * 100 / p1.totalBytes;
                                pbavn32.setProgress((int) progressPercent);
                                pnavn32.setText(String.valueOf((int) progressPercent) + "%");
                                mbavn32.setText(Utils.getProgressDisplayLine(p1.currentBytes, p1.totalBytes));
                                pbavn32.setIndeterminate(false);

                            }
                        })
                        .start(new OnDownloadListener(){
                            @Override
                            public void onDownloadComplete() {
                                btnsavn32.setEnabled(false);
                                btncavn32.setEnabled(false);
                                btnsavn32.setText("start");


                            }

                            @Override
                            public void onError(Error p1) {
                                btnsavn32.setText("start");
                                btncavn32.setEnabled(false);
                                btnsavn32.setEnabled(true);
                                pbavn32.setProgress(0);
                                avn32 = 0;
                                mbavn32.setText("0mb / 0mb");
                                pnavn32.setText("0%");

                            }
                        });
                }
            });

        btncavn32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    PRDownloader.cancel(avn32);
                }
            });
    }




    void showdownatw64(){
        alert = new AlertDialog.Builder(getActivity()).create();
        alert.setContentView(R.layout.donload_progress);
        alert.setView(alert.findViewById(R.id.rootdonlot));
        alert.setCancelable(true);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(alert.getWindow().getAttributes());     
        alert.getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT,ViewGroup.LayoutParams.WRAP_CONTENT);
        alert.getWindow().setAttributes(lp);
        alert.getWindow().setGravity(Gravity.BOTTOM);
        alert.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        alert.getWindow().getAttributes().windowAnimations = R.style.DownloadDialogAnimation;
        alert.show();

        pbatw64 = alert.findViewById(R.id.donload_progress);
        mbatw64 = alert.findViewById(R.id.embe);
        pnatw64 = alert.findViewById(R.id.persen);
        btnsatw64 = alert.findViewById(R.id.btnstartdon);
        btncatw64 = alert.findViewById(R.id.btncancel);

        if (Status.PAUSED == PRDownloader.getStatus(atw64)) {
            btnsatw64.setText("Resume");
            btncatw64.setEnabled(true);
            long progressPercent = loadatw64.currentBytes * 100 / loadatw64.totalBytes;
            pbatw64.setProgress((int) progressPercent);
            pnatw64.setText(String.valueOf((int) progressPercent) + "%");
            mbatw64.setText(Utils.getProgressDisplayLine(loadatw64.currentBytes, loadatw64.totalBytes));
        } else 
        if (Status.RUNNING == PRDownloader.getStatus(atw64)) {
            btnsatw64.setText("Pause");
            btncatw64.setEnabled(true);

        } 


        btnsatw64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {

                    if (Status.PAUSED == PRDownloader.getStatus(atw64)) {
                        PRDownloader.resume(atw64);
                        return;
                    } else 
                    if (Status.RUNNING == PRDownloader.getStatus(atw64)) {
                        PRDownloader.pause(atw64);
                        return;
                    }

                    pbatw64.setIndeterminate(true);



                    atw64 = PRDownloader.download(urlATW64,"/storage/emulated/0/","XONTWOL TAIWAN 64BIT.apk")
                        .build()
                        .setOnStartOrResumeListener(new OnStartOrResumeListener(){
                            @Override
                            public void onStartOrResume() {
                                pbatw64.setIndeterminate(false);
                                pbatw64.setEnabled(true);
                                btncatw64.setEnabled(true);
                                btnsatw64.setText("pause");

                            }
                        })
                        .setOnPauseListener(new OnPauseListener(){

                            @Override
                            public void onPause() {
                                btncatw64.setEnabled(true);
                                btnsatw64.setText("resume");
                            }
                        })
                        .setOnCancelListener(new OnCancelListener(){
                            @Override
                            public void onCancel() {
                                btnsatw64.setText("start");
                                btncatw64.setEnabled(false);
                                pbatw64.setProgress(0);
                                pnatw64.setText("0%");
                                mbatw64.setText("0mb");
                                atw64 = 0;
                                pbatw64.setIndeterminate(false);


                            }
                        })
                        .setOnProgressListener(new OnProgressListener(){
                            @Override
                            public void onProgress(Progress p1) {
                                loadatw64 = p1;
                                long progressPercent = p1.currentBytes * 100 / p1.totalBytes;
                                pbatw64.setProgress((int) progressPercent);
                                pnatw64.setText(String.valueOf((int) progressPercent) + "%");
                                mbatw64.setText(Utils.getProgressDisplayLine(p1.currentBytes, p1.totalBytes));
                                pbatw64.setIndeterminate(false);

                            }
                        })
                        .start(new OnDownloadListener(){
                            @Override
                            public void onDownloadComplete() {
                                btnsatw64.setEnabled(false);
                                btncatw64.setEnabled(false);
                                btnsatw64.setText("start");


                            }

                            @Override
                            public void onError(Error p1) {
                                btnsatw64.setText("start");
                                btncatw64.setEnabled(false);
                                btnsatw64.setEnabled(true);
                                pbatw64.setProgress(0);
                                atw64 = 0;
                                mbatw64.setText("0mb / 0mb");
                                pnatw64.setText("0%");

                            }
                        });
                }
            });

        btncatw64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    PRDownloader.cancel(atw64);
                }
            });
    }

    void showdownotw64(){
        alert = new AlertDialog.Builder(getActivity()).create();
        alert.setContentView(R.layout.donload_progress);
        alert.setView(alert.findViewById(R.id.rootdonlot));
        alert.setCancelable(true);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(alert.getWindow().getAttributes());     
        alert.getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT,ViewGroup.LayoutParams.WRAP_CONTENT);
        alert.getWindow().setAttributes(lp);
        alert.getWindow().setGravity(Gravity.BOTTOM);
        alert.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        alert.getWindow().getAttributes().windowAnimations = R.style.DownloadDialogAnimation;
        alert.show();

        pbotw64 = alert.findViewById(R.id.donload_progress);
        mbotw64 = alert.findViewById(R.id.embe);
        pnotw64 = alert.findViewById(R.id.persen);
        btnsotw64 = alert.findViewById(R.id.btnstartdon);
        btncotw64 = alert.findViewById(R.id.btncancel);

        if (Status.PAUSED == PRDownloader.getStatus(otw64)) {
            btnsotw64.setText("Resume");
            btncotw64.setEnabled(true);
            long progressPercent = loadotw64.currentBytes * 100 / loadotw64.totalBytes;
            pbotw64.setProgress((int) progressPercent);
            pnotw64.setText(String.valueOf((int) progressPercent) + "%");
            mbotw64.setText(Utils.getProgressDisplayLine(loadotw64.currentBytes, loadotw64.totalBytes));
        } else 
        if (Status.RUNNING == PRDownloader.getStatus(otw64)) {
            btnsotw64.setText("Pause");
            btncotw64.setEnabled(true);

        } 


        btnsotw64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {

                    if (Status.PAUSED == PRDownloader.getStatus(otw64)) {
                        PRDownloader.resume(otw64);
                        return;
                    } else 
                    if (Status.RUNNING == PRDownloader.getStatus(otw64)) {
                        PRDownloader.pause(otw64);
                        return;
                    }

                    pbotw64.setIndeterminate(true);



                    otw64 = PRDownloader.download(urlOTW64,"/storage/emulated/0/","XONTWOL TAIWAN 64BIT.obb")
                        .build()
                        .setOnStartOrResumeListener(new OnStartOrResumeListener(){
                            @Override
                            public void onStartOrResume() {
                                pbotw64.setIndeterminate(false);
                                pbotw64.setEnabled(true);
                                btncotw64.setEnabled(true);
                                btnsotw64.setText("pause");

                            }
                        })
                        .setOnPauseListener(new OnPauseListener(){

                            @Override
                            public void onPause() {
                                btncotw64.setEnabled(true);
                                btnsotw64.setText("resume");
                            }
                        })
                        .setOnCancelListener(new OnCancelListener(){
                            @Override
                            public void onCancel() {
                                btnsotw64.setText("start");
                                btncotw64.setEnabled(false);
                                pbotw64.setProgress(0);
                                pnotw64.setText("0%");
                                mbotw64.setText("0mb");
                                otw64 = 0;
                                pbotw64.setIndeterminate(false);


                            }
                        })
                        .setOnProgressListener(new OnProgressListener(){
                            @Override
                            public void onProgress(Progress p1) {
                                loadotw64 = p1;
                                long progressPercent = p1.currentBytes * 100 / p1.totalBytes;
                                pbotw64.setProgress((int) progressPercent);
                                pnotw64.setText(String.valueOf((int) progressPercent) + "%");
                                mbotw64.setText(Utils.getProgressDisplayLine(p1.currentBytes, p1.totalBytes));
                                pbotw64.setIndeterminate(false);

                            }
                        })
                        .start(new OnDownloadListener(){
                            @Override
                            public void onDownloadComplete() {
                                btnsotw64.setEnabled(false);
                                btncotw64.setEnabled(false);
                                btnsotw64.setText("start");


                            }

                            @Override
                            public void onError(Error p1) {
                                btnsotw64.setText("start");
                                btncotw64.setEnabled(false);
                                btnsotw64.setEnabled(true);
                                pbotw64.setProgress(0);
                                otw64 = 0;
                                mbotw64.setText("0mb / 0mb");
                                pnotw64.setText("0%");

                            }
                        });
                }
            });

        btncotw64.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    PRDownloader.cancel(otw64);
                }
            });
    }

    void showdownotw32(){
        alert = new AlertDialog.Builder(getActivity()).create();
        alert.setContentView(R.layout.donload_progress);
        alert.setView(alert.findViewById(R.id.rootdonlot));
        alert.setCancelable(true);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(alert.getWindow().getAttributes());     
        alert.getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT,ViewGroup.LayoutParams.WRAP_CONTENT);
        alert.getWindow().setAttributes(lp);
        alert.getWindow().setGravity(Gravity.BOTTOM);
        alert.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        alert.getWindow().getAttributes().windowAnimations = R.style.DownloadDialogAnimation;
        alert.show();

        pbotw32 = alert.findViewById(R.id.donload_progress);
        mbotw32 = alert.findViewById(R.id.embe);
        pnotw32 = alert.findViewById(R.id.persen);
        btnsotw32 = alert.findViewById(R.id.btnstartdon);
        btncotw32 = alert.findViewById(R.id.btncancel);

        if (Status.PAUSED == PRDownloader.getStatus(otw32)) {
            btnsotw32.setText("Resume");
            btncotw32.setEnabled(true);
            long progressPercent = loadotw32.currentBytes * 100 / loadotw32.totalBytes;
            pbotw32.setProgress((int) progressPercent);
            pnotw32.setText(String.valueOf((int) progressPercent) + "%");
            mbotw32.setText(Utils.getProgressDisplayLine(loadotw32.currentBytes, loadotw32.totalBytes));
        } else 
        if (Status.RUNNING == PRDownloader.getStatus(otw32)) {
            btnsotw32.setText("Pause");
            btncotw32.setEnabled(true);

        } 


        btnsotw32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {

                    if (Status.PAUSED == PRDownloader.getStatus(otw32)) {
                        PRDownloader.resume(otw32);
                        return;
                    } else 
                    if (Status.RUNNING == PRDownloader.getStatus(otw32)) {
                        PRDownloader.pause(otw32);
                        return;
                    }

                    pbotw32.setIndeterminate(true);



                    otw32 = PRDownloader.download(urlOTW32,"/storage/emulated/0/","XONTWOL TAIWAN 32BIT.obb")
                        .build()
                        .setOnStartOrResumeListener(new OnStartOrResumeListener(){
                            @Override
                            public void onStartOrResume() {
                                pbotw32.setIndeterminate(false);
                                pbotw32.setEnabled(true);
                                btncotw32.setEnabled(true);
                                btnsotw32.setText("pause");

                            }
                        })
                        .setOnPauseListener(new OnPauseListener(){

                            @Override
                            public void onPause() {
                                btncotw32.setEnabled(true);
                                btnsotw32.setText("resume");
                            }
                        })
                        .setOnCancelListener(new OnCancelListener(){
                            @Override
                            public void onCancel() {
                                btnsotw32.setText("start");
                                btncotw32.setEnabled(false);
                                pbotw32.setProgress(0);
                                pnotw32.setText("0%");
                                mbotw32.setText("0mb");
                                otw32 = 0;
                                pbotw32.setIndeterminate(false);


                            }
                        })
                        .setOnProgressListener(new OnProgressListener(){
                            @Override
                            public void onProgress(Progress p1) {
                                loadotw32 = p1;
                                long progressPercent = p1.currentBytes * 100 / p1.totalBytes;
                                pbotw32.setProgress((int) progressPercent);
                                pnotw32.setText(String.valueOf((int) progressPercent) + "%");
                                mbotw32.setText(Utils.getProgressDisplayLine(p1.currentBytes, p1.totalBytes));
                                pbotw32.setIndeterminate(false);

                            }
                        })
                        .start(new OnDownloadListener(){
                            @Override
                            public void onDownloadComplete() {
                                btnsotw32.setEnabled(false);
                                btncotw32.setEnabled(false);
                                btnsotw32.setText("start");


                            }

                            @Override
                            public void onError(Error p1) {
                                btnsotw32.setText("start");
                                btncotw32.setEnabled(false);
                                btnsotw32.setEnabled(true);
                                pbotw32.setProgress(0);
                                otw32 = 0;
                                mbotw32.setText("0mb / 0mb");
                                pnotw32.setText("0%");

                            }
                        });
                }
            });

        btncotw32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    PRDownloader.cancel(otw32);
                }
            });
    }

    void showdownatw32(){
        alert = new AlertDialog.Builder(getActivity()).create();
        alert.setContentView(R.layout.donload_progress);
        alert.setView(alert.findViewById(R.id.rootdonlot));
        alert.setCancelable(true);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(alert.getWindow().getAttributes());     
        alert.getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT,ViewGroup.LayoutParams.WRAP_CONTENT);
        alert.getWindow().setAttributes(lp);
        alert.getWindow().setGravity(Gravity.BOTTOM);
        alert.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        alert.getWindow().getAttributes().windowAnimations = R.style.DownloadDialogAnimation;
        alert.show();

        pbatw32 = alert.findViewById(R.id.donload_progress);
        mbatw32 = alert.findViewById(R.id.embe);
        pnatw32 = alert.findViewById(R.id.persen);
        btnsatw32 = alert.findViewById(R.id.btnstartdon);
        btncatw32 = alert.findViewById(R.id.btncancel);

        if (Status.PAUSED == PRDownloader.getStatus(atw32)) {
            btnsatw32.setText("Resume");
            btncatw32.setEnabled(true);
            long progressPercent = loadatw32.currentBytes * 100 / loadatw32.totalBytes;
            pbatw32.setProgress((int) progressPercent);
            pnatw32.setText(String.valueOf((int) progressPercent) + "%");
            mbatw32.setText(Utils.getProgressDisplayLine(loadatw32.currentBytes, loadatw32.totalBytes));
        } else 
        if (Status.RUNNING == PRDownloader.getStatus(atw32)) {
            btnsatw32.setText("Pause");
            btncatw32.setEnabled(true);

        } 


        btnsatw32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {

                    if (Status.PAUSED == PRDownloader.getStatus(atw32)) {
                        PRDownloader.resume(atw32);
                        return;
                    } else 
                    if (Status.RUNNING == PRDownloader.getStatus(atw32)) {
                        PRDownloader.pause(atw32);
                        return;
                    }

                    pbatw32.setIndeterminate(true);



                    atw32 = PRDownloader.download(urlATW32,"/storage/emulated/0/","XONTWOL TAIWAN 32BIT.apk")
                        .build()
                        .setOnStartOrResumeListener(new OnStartOrResumeListener(){
                            @Override
                            public void onStartOrResume() {
                                pbatw32.setIndeterminate(false);
                                pbatw32.setEnabled(true);
                                btncatw32.setEnabled(true);
                                btnsatw32.setText("pause");

                            }
                        })
                        .setOnPauseListener(new OnPauseListener(){

                            @Override
                            public void onPause() {
                                btncatw32.setEnabled(true);
                                btnsatw32.setText("resume");
                            }
                        })
                        .setOnCancelListener(new OnCancelListener(){
                            @Override
                            public void onCancel() {
                                btnsatw32.setText("start");
                                btncatw32.setEnabled(false);
                                pbatw32.setProgress(0);
                                pnatw32.setText("0%");
                                mbatw32.setText("0mb");
                                atw32 = 0;
                                pbatw32.setIndeterminate(false);


                            }
                        })
                        .setOnProgressListener(new OnProgressListener(){
                            @Override
                            public void onProgress(Progress p1) {
                                loadatw32 = p1;
                                long progressPercent = p1.currentBytes * 100 / p1.totalBytes;
                                pbatw32.setProgress((int) progressPercent);
                                pnatw32.setText(String.valueOf((int) progressPercent) + "%");
                                mbatw32.setText(Utils.getProgressDisplayLine(p1.currentBytes, p1.totalBytes));
                                pbatw32.setIndeterminate(false);

                            }
                        })
                        .start(new OnDownloadListener(){
                            @Override
                            public void onDownloadComplete() {
                                btnsatw32.setEnabled(false);
                                btncatw32.setEnabled(false);
                                btnsatw32.setText("start");


                            }

                            @Override
                            public void onError(Error p1) {
                                btnsatw32.setText("start");
                                btncatw32.setEnabled(false);
                                btnsatw32.setEnabled(true);
                                pbatw32.setProgress(0);
                                atw32 = 0;
                                mbatw32.setText("0mb / 0mb");
                                pnatw32.setText("0%");

                            }
                        });
                }
            });

        btncatw32.setOnClickListener(new OnClickListener(){
                @Override
                public void onClick(View p1) {
                    PRDownloader.cancel(atw32);
                }
            });
    }




    
    
    

}


