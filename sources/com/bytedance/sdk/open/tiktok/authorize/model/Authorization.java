package com.bytedance.sdk.open.tiktok.authorize.model;

import android.os.Bundle;
import com.bytedance.sdk.open.tiktok.common.model.BaseReq;
import com.bytedance.sdk.open.tiktok.common.model.BaseResp;

/* JADX INFO: loaded from: classes2.dex */
public class Authorization {

    public static class Request extends BaseReq {
        public String clientKey;
        public String optionalScope0;
        public String optionalScope1;
        public String redirectUri;
        public String scope;
        public String state;

        public Request() {
        }

        public Request(Bundle r1) {
            fromBundle(r1);
        }

        @Override // com.bytedance.sdk.open.tiktok.common.model.BaseReq
        public void fromBundle(Bundle r2) {
            super.fromBundle(r2);
            this.state = r2.getString("_bytedance_params_state");
            this.clientKey = r2.getString("_bytedance_params_client_key");
            this.redirectUri = r2.getString("_bytedance_params_redirect_uri");
            this.scope = r2.getString("_bytedance_params_scope");
            this.optionalScope0 = r2.getString("_bytedance_params_optional_scope0");
            this.optionalScope1 = r2.getString("_bytedance_params_optional_scope1");
        }

        public String getClientKey() {
            return this.clientKey;
        }

        @Override // com.bytedance.sdk.open.tiktok.common.model.BaseReq
        public int getType() {
            return 1;
        }

        @Override // com.bytedance.sdk.open.tiktok.common.model.BaseReq
        public void toBundle(Bundle r3) {
            super.toBundle(r3);
            r3.putString("_bytedance_params_state", this.state);
            r3.putString("_bytedance_params_client_key", this.clientKey);
            r3.putString("_bytedance_params_redirect_uri", this.redirectUri);
            r3.putString("_bytedance_params_scope", this.scope);
            r3.putString("_bytedance_params_optional_scope0", this.optionalScope0);
            r3.putString("_bytedance_params_optional_scope1", this.optionalScope1);
        }
    }

    public static class Response extends BaseResp {
        public String authCode;
        public String grantedPermissions;
        public String state;

        public Response() {
        }

        public Response(Bundle r1) {
            fromBundle(r1);
        }

        @Override // com.bytedance.sdk.open.tiktok.common.model.BaseResp
        public void fromBundle(Bundle r2) {
            super.fromBundle(r2);
            this.authCode = r2.getString("_bytedance_params_authcode");
            this.state = r2.getString("_bytedance_params_state");
            this.grantedPermissions = r2.getString("_bytedance_params_granted_permission");
        }

        @Override // com.bytedance.sdk.open.tiktok.common.model.BaseResp
        public int getType() {
            return 2;
        }

        @Override // com.bytedance.sdk.open.tiktok.common.model.BaseResp
        public void toBundle(Bundle r3) {
            super.toBundle(r3);
            r3.putString("_bytedance_params_authcode", this.authCode);
            r3.putString("_bytedance_params_state", this.state);
            r3.putString("_bytedance_params_granted_permission", this.grantedPermissions);
        }
    }

    public Authorization() {
    }
}
