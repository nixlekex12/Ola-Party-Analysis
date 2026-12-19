package net.ihago.money.api.rechargepoint;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGuideInfoRsp extends AndroidMessage<GetGuideInfoRsp, Builder> {
    public static final ProtoAdapter<GetGuideInfoRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetGuideInfoRsp> CREATOR = null;
    public static final String DEFAULT_PROMPT = "";
    public static final String DEFAULT_URL = "";
    public static final Boolean DEFAULT_VISIBLE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final Map<String, String> icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String prompt;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean visible;

    public static final class Builder extends Message.Builder<GetGuideInfoRsp, Builder> {
        public Map<String, String> icon;
        public String prompt;
        public Result result;
        public String url;
        public boolean visible;

        public Builder() {
            this.icon = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGuideInfoRsp build() {
            return new GetGuideInfoRsp(this.result, Boolean.valueOf(this.visible), this.prompt, this.url, this.icon, super.buildUnknownFields());
        }

        public Builder icon(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.icon = r1;
            return this;
        }

        public Builder prompt(String r1) {
            this.prompt = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }

        public Builder visible(Boolean r1) {
            this.visible = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetGuideInfoRsp> r0 = ProtoAdapter.newMessageAdapter(GetGuideInfoRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VISIBLE = Boolean.FALSE;
    }

    public GetGuideInfoRsp(Result r8, Boolean r9, String r10, String r11, Map<String, String> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetGuideInfoRsp(Result r2, Boolean r3, String r4, String r5, Map<String, String> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.visible = r3;
        this.prompt = r4;
        this.url = r5;
        this.icon = Internal.immutableCopyOf(RemoteMessageConst.Notification.ICON, r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGuideInfoRsp) == true) goto L8;
        return false;
    L8:
        GetGuideInfoRsp r6 = (GetGuideInfoRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.visible, r6.visible) == false) goto L21;
        if (Internal.equals(this.prompt, r6.prompt) == false) goto L21;
        if (Internal.equals(this.url, r6.url) == false) goto L21;
        if (this.icon.equals(r6.icon) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.visible;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.prompt;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.url;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.icon.hashCode();
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.visible = this.visible.booleanValue();
        r0.prompt = this.prompt;
        r0.url = this.url;
        r0.icon = Internal.copyOf(this.icon);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
