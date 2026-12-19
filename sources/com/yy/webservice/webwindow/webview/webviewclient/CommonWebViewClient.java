package com.yy.webservice.webwindow.webview.webviewclient;

import android.webkit.WebView;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes10.dex */
public class CommonWebViewClient {
    private CommonWebViewClient mClient;
    protected ClientParams mParams;

    public static final enum ClientType extends Enum<ClientType> {
        private static final /* synthetic */ ClientType[] $VALUES = null;
        public static final ClientType APP = null;
        public static final ClientType BROWSER = null;
        public static final ClientType HOSTNOTHING = null;
        public static final ClientType SCHEMENOTHING = null;
        private int value;

        static {
            ClientType r0 = new ClientType(GrsBaseInfo.CountryCodeSource.APP, 0, 1);
            APP = r0;
            ClientType r1 = new ClientType("BROWSER", 1, 2);
            BROWSER = r1;
            ClientType r4 = new ClientType("HOSTNOTHING", 2, 3);
            HOSTNOTHING = r4;
            ClientType r6 = new ClientType("SCHEMENOTHING", 3, 4);
            SCHEMENOTHING = r6;
            $VALUES = new ClientType[]{r0, r1, r4, r6};
        }

        private ClientType(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static ClientType valueOf(int r1) {
            if (r1 == 1) goto L15;
            if (r1 == 2) goto L13;
            if (r1 == 3) goto L11;
            return SCHEMENOTHING;
        L11:
            return HOSTNOTHING;
        L13:
            return BROWSER;
        L15:
            return APP;
        }

        public static ClientType valueOf(String r1) {
            return (ClientType) Enum.valueOf(ClientType.class, r1);
        }

        public static ClientType[] values() {
            return (ClientType[]) $VALUES.clone();
        }

        public int value() {
            return this.value;
        }
    }

    public static final enum LoadValue extends Enum<LoadValue> {
        private static final /* synthetic */ LoadValue[] $VALUES = null;
        public static final LoadValue FALSE = null;
        public static final LoadValue NOT_CATCH = null;
        public static final LoadValue TRUE = null;

        static {
            LoadValue r0 = new LoadValue("TRUE", 0);
            TRUE = r0;
            LoadValue r1 = new LoadValue("FALSE", 1);
            FALSE = r1;
            LoadValue r3 = new LoadValue("NOT_CATCH", 2);
            NOT_CATCH = r3;
            $VALUES = new LoadValue[]{r0, r1, r3};
        }

        private LoadValue(String r1, int r2) {
            super(r1, r2);
        }

        public static LoadValue valueOf(String r1) {
            return (LoadValue) Enum.valueOf(LoadValue.class, r1);
        }

        public static LoadValue[] values() {
            return (LoadValue[]) $VALUES.clone();
        }
    }

    public CommonWebViewClient() {
    }

    public CommonWebViewClient(CommonWebViewClient r1) {
        this.mClient = r1;
    }

    public void setDecorate(CommonWebViewClient r1) {
        this.mClient = r1;
    }

    public void setParams(ClientParams r1) {
        this.mParams = r1;
    }

    public LoadValue shouldOverrideUrlLoading(WebView r2, String r3) {
        CommonWebViewClient r0 = this.mClient;
        if (r0 == null) goto L10;
        LoadValue r4 = r0.shouldOverrideUrlLoading(r2, r3);
        if (LoadValue.TRUE.equals(r4) == false) goto L7;
    L8:
        return r4;
    L7:
        if (LoadValue.FALSE.equals(r4) == true) goto L8;
    L10:
        return LoadValue.NOT_CATCH;
    }
}
