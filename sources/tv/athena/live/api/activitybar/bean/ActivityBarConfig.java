package tv.athena.live.api.activitybar.bean;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import tv.athena.live.api.activitybar.service.ErrorCallBack;
import tv.athena.live.api.activitybar.service.IActivityBarUI;
import tv.athena.live.api.activitybar.service.IConfigNavigation;
import tv.athena.live.api.activitybar.service.IJsApiModule;

/* JADX INFO: loaded from: classes12.dex */
public class ActivityBarConfig {
    private Builder builder;

    public static class Builder {
        private ErrorCallBack errorCallback;
        private IActivityBarUI iActivityBarUI;
        private Integer id;
        private String jsRegisterName;
        private List<IJsApiModule> lists;
        private Map<String, String> params;
        private IConfigNavigation titleView;

        public Builder() {
            this.lists = new ArrayList();
        }

        static /* synthetic */ ErrorCallBack access$000(Builder r0) {
            return r0.errorCallback;
        }

        static /* synthetic */ ErrorCallBack access$002(Builder r0, ErrorCallBack r1) {
            r0.errorCallback = r1;
            return r1;
        }

        static /* synthetic */ String access$100(Builder r0) {
            return r0.jsRegisterName;
        }

        static /* synthetic */ String access$102(Builder r0, String r1) {
            r0.jsRegisterName = r1;
            return r1;
        }

        static /* synthetic */ IActivityBarUI access$200(Builder r0) {
            return r0.iActivityBarUI;
        }

        static /* synthetic */ IActivityBarUI access$202(Builder r0, IActivityBarUI r1) {
            r0.iActivityBarUI = r1;
            return r1;
        }

        static /* synthetic */ Integer access$300(Builder r0) {
            return r0.id;
        }

        static /* synthetic */ Integer access$302(Builder r0, Integer r1) {
            r0.id = r1;
            return r1;
        }

        static /* synthetic */ List access$400(Builder r0) {
            return r0.lists;
        }

        static /* synthetic */ List access$402(Builder r0, List r1) {
            r0.lists = r1;
            return r1;
        }

        static /* synthetic */ IConfigNavigation access$500(Builder r0) {
            return r0.titleView;
        }

        static /* synthetic */ IConfigNavigation access$502(Builder r0, IConfigNavigation r1) {
            r0.titleView = r1;
            return r1;
        }

        static /* synthetic */ Map access$600(Builder r0) {
            return r0.params;
        }

        static /* synthetic */ Map access$602(Builder r0, Map r1) {
            r0.params = r1;
            return r1;
        }

        public Builder addIJsApiModule(IJsApiModule r6) {
            if (r6 != null) goto L4;
            return this;
        L4:
            String r0 = r6.moduleName();
            if (TextUtils.isEmpty(r0) == false) goto L8;
            return this;
        L8:
            if (this.lists.size() != 0) goto L10;
            this.lists.add(r6);
        L25:
            return this;
        L10:
            int r1 = this.lists.size();
            int r2 = 0;
        L12:
            if (r2 >= r1) goto L22;
        L20:
            e = move-exception;
            e.printStackTrace();
            goto L22
        L14:
            if (this.lists.get(r2).moduleName().equals(r0) == true) goto L16;
            r2 = r2 + 1;
            goto L12
        L16:
            if (this.lists.get(r2) == null) goto L23;
            this.lists.get(r2).release();     // Catch: Exception -> L20
        L23:
            if (r2 == (-1)) goto L25;
            this.lists.set(r2, r6);
        L22:
            r2 = -1;
            goto L23
        }

        public ActivityBarConfig build() {
            return new ActivityBarConfig(this);
        }

        public Builder setErrorCallback(ErrorCallBack r1) {
            this.errorCallback = r1;
            return this;
        }

        public Builder setIActivityBarUI(IActivityBarUI r1) {
            this.iActivityBarUI = r1;
            return this;
        }

        public Builder setIConfigNavigation(IConfigNavigation r1) {
            this.titleView = r1;
            return this;
        }

        public Builder setId(Integer r1) {
            this.id = r1;
            return this;
        }

        public Builder setJsRegisterName(String r1) {
            this.jsRegisterName = r1;
            return this;
        }

        public Builder setUrlCommonParams(Map<String, String> r1) {
            this.params = r1;
            return this;
        }
    }

    public ActivityBarConfig() {
        this.builder = new Builder();
    }

    public ActivityBarConfig(Builder r1) {
        this.builder = r1;
    }

    public void addIJsApiModules(List<IJsApiModule> r2) {
        Builder.access$402(this.builder, r2);
    }

    public ErrorCallBack getErrorCallback() {
        return Builder.access$000(this.builder);
    }

    public IActivityBarUI getIActivityBarUI() {
        return Builder.access$200(this.builder);
    }

    public IConfigNavigation getIConfigNavigation() {
        return Builder.access$500(this.builder);
    }

    public List<IJsApiModule> getIJsApiModules() {
        return Builder.access$400(this.builder);
    }

    public Integer getId() {
        return Builder.access$300(this.builder);
    }

    public String getJsRegisterName() {
        return Builder.access$100(this.builder);
    }

    public Map<String, String> getUrlCommonParams() {
        return Builder.access$600(this.builder);
    }

    public void setErrorCallback(ErrorCallBack r2) {
        Builder.access$002(this.builder, r2);
    }

    public void setIActivityBarUI(IActivityBarUI r2) {
        Builder.access$202(this.builder, r2);
    }

    public void setIConfigNavigation(IConfigNavigation r2) {
        Builder.access$502(this.builder, r2);
    }

    public void setId(Integer r2) {
        Builder.access$302(this.builder, r2);
    }

    public void setJsRegisterName(String r2) {
        Builder.access$102(this.builder, r2);
    }

    public void setUrlCommonParams(Map<String, String> r2) {
        Builder.access$602(this.builder, r2);
    }
}
