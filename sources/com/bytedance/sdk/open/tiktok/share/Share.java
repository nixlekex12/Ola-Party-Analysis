package com.bytedance.sdk.open.tiktok.share;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import com.bytedance.sdk.open.tiktok.base.AnchorObject;
import com.bytedance.sdk.open.tiktok.base.MediaContent;
import com.bytedance.sdk.open.tiktok.base.MicroAppInfo;
import com.bytedance.sdk.open.tiktok.common.model.BaseReq;
import com.bytedance.sdk.open.tiktok.common.model.BaseResp;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class Share {

    public static class Request extends BaseReq {
        public AnchorObject mAnchorInfo;
        public String mCallerPackage;
        public String mClientKey;
        public ArrayList<String> mHashTagList;
        public MediaContent mMediaContent;
        public MicroAppInfo mMicroAppInfo;
        public String mState;
        public int mTargetSceneType;

        public Request() {
        }

        public Request(Bundle r1) {
            fromBundle(r1);
        }

        @Override // com.bytedance.sdk.open.tiktok.common.model.BaseReq
        @SuppressLint({"MissingSuperCall"})
        public boolean checkArgs() {
            MediaContent r0 = this.mMediaContent;
            if (r0 != null) goto L7;
            Log.e("Aweme.OpenSDK.Share", "checkArgs fail ,mediaContent is null");
            return false;
        L7:
            return r0.checkArgs();
        }

        @Override // com.bytedance.sdk.open.tiktok.common.model.BaseReq
        @SuppressLint({"MissingSuperCall"})
        public void fromBundle(Bundle r3) {
            super.fromBundle(r3);
            this.mCallerPackage = r3.getString("_aweme_open_sdk_params_caller_package");
            this.callerLocalEntry = r3.getString("_aweme_open_sdk_params_caller_local_entry");
            this.mState = r3.getString("_aweme_open_sdk_params_state");
            this.mClientKey = r3.getString("_aweme_open_sdk_params_client_key");
            this.mTargetSceneType = r3.getInt("_aweme_open_sdk_params_target_landpage_scene", 0);
            this.mHashTagList = r3.getStringArrayList("_aweme_open_sdk_params_hashtag_list");
            this.mMediaContent = MediaContent.Builder.fromBundle(r3);
            this.mMicroAppInfo = MicroAppInfo.unserialize(r3);
            this.mAnchorInfo = AnchorObject.unserialize(r3);
        }

        @Override // com.bytedance.sdk.open.tiktok.common.model.BaseReq
        public int getType() {
            return 3;
        }

        @Override // com.bytedance.sdk.open.tiktok.common.model.BaseReq
        @SuppressLint({"MissingSuperCall"})
        public void toBundle(Bundle r3) {
            super.toBundle(r3);
            r3.putString("_aweme_open_sdk_params_caller_local_entry", this.callerLocalEntry);
            r3.putString("_aweme_open_sdk_params_client_key", this.mClientKey);
            r3.putString("_aweme_open_sdk_params_caller_package", this.mCallerPackage);
            r3.putString("_aweme_open_sdk_params_state", this.mState);
            r3.putAll(MediaContent.Builder.toBundle(this.mMediaContent));
            r3.putInt("_aweme_open_sdk_params_target_landpage_scene", this.mTargetSceneType);
            ArrayList<String> r0 = this.mHashTagList;
            if (r0 != null) goto L5;
        L7:
            MicroAppInfo r1 = this.mMicroAppInfo;
            if (r1 == null) goto L10;
            r1.serialize(r3);
        L10:
            AnchorObject r2 = this.mAnchorInfo;
            if (r2 != null) goto L13;
            return;
        L13:
            if (r2.getAnchorBusinessType() != 10) goto L17;
            this.mAnchorInfo.serialize(r3);
            return;
        L17:
            return;
        L5:
            if (r0.size() <= 0) goto L7;
            r3.putString("_aweme_open_sdk_params_target_scene", this.mHashTagList.get(0));
            r3.putStringArrayList("_aweme_open_sdk_params_hashtag_list", this.mHashTagList);
            goto L7
        }
    }

    public static class Response extends BaseResp {
        public String state;
        public int subErrorCode;

        public Response() {
        }

        public Response(Bundle r1) {
            fromBundle(r1);
        }

        @Override // com.bytedance.sdk.open.tiktok.common.model.BaseResp
        @SuppressLint({"MissingSuperCall"})
        public void fromBundle(Bundle r3) {
            this.errorCode = r3.getInt("_aweme_open_sdk_params_error_code");
            this.errorMsg = r3.getString("_aweme_open_sdk_params_error_msg");
            this.extras = r3.getBundle("_bytedance_params_extra");
            this.state = r3.getString("_aweme_open_sdk_params_state");
            this.subErrorCode = r3.getInt("_aweme_open_sdk_params_sub_error_code", -1000);
        }

        @Override // com.bytedance.sdk.open.tiktok.common.model.BaseResp
        public int getType() {
            return 4;
        }

        @Override // com.bytedance.sdk.open.tiktok.common.model.BaseResp
        @SuppressLint({"MissingSuperCall"})
        public void toBundle(Bundle r3) {
            r3.putInt("_aweme_open_sdk_params_error_code", this.errorCode);
            r3.putString("_aweme_open_sdk_params_error_msg", this.errorMsg);
            r3.putInt("_aweme_open_sdk_params_type", getType());
            r3.putBundle("_bytedance_params_extra", this.extras);
            r3.putString("_aweme_open_sdk_params_state", this.state);
            r3.putInt("_aweme_open_sdk_params_sub_error_code", this.subErrorCode);
        }
    }

    public Share() {
    }
}
