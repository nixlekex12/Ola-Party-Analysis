package tv.athena.live.api.activitybar.service;

/* JADX INFO: loaded from: classes12.dex */
public interface IJsApiModule {

    public interface IJSCallback {
        void invokeCallback(String r1);
    }

    public interface IJsApiMethod {
        String invoke(String r1, String r2, IJsSupportWebApi r3);

        String methodName();
    }

    String invoke(String r1, String r2, String r3, IJsSupportWebApi r4);

    String moduleName();

    void release();
}
