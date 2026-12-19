package net.ihago.official.srv.group;

import android.os.Parcelable;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGroupInfoByGidRes extends AndroidMessage<GetGroupInfoByGidRes, Builder> {
    public static final ProtoAdapter<GetGroupInfoByGidRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGroupInfoByGidRes> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_BG_URL = "";
    public static final String DEFAULT_BOTTOM_BG = "";
    public static final String DEFAULT_THEME_ID = "";
    public static final String DEFAULT_THEME_NAME = "";
    public static final String DEFAULT_TOP_BG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 18)
    public final String bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String bottom_bg;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String theme_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String theme_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final String top_bg;

    public static final class Builder extends Message.Builder<GetGroupInfoByGidRes, Builder> {
        public String avatar;
        public String bg_url;
        public String bottom_bg;
        public Result result;
        public String theme_id;
        public String theme_name;
        public String top_bg;

        public Builder() {
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        public Builder bg_url(String r1) {
            this.bg_url = r1;
            return this;
        }

        public Builder bottom_bg(String r1) {
            this.bottom_bg = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGroupInfoByGidRes build() {
            return new GetGroupInfoByGidRes(this.result, this.theme_id, this.theme_name, this.bg_url, this.top_bg, this.bottom_bg, this.avatar, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder theme_id(String r1) {
            this.theme_id = r1;
            return this;
        }

        public Builder theme_name(String r1) {
            this.theme_name = r1;
            return this;
        }

        public Builder top_bg(String r1) {
            this.top_bg = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGroupInfoByGidRes> r0 = ProtoAdapter.newMessageAdapter(GetGroupInfoByGidRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGroupInfoByGidRes(Result r10, String r11, String r12, String r13, String r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetGroupInfoByGidRes(Result r2, String r3, String r4, String r5, String r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.theme_id = r3;
        this.theme_name = r4;
        this.bg_url = r5;
        this.top_bg = r6;
        this.bottom_bg = r7;
        this.avatar = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGroupInfoByGidRes) == true) goto L8;
        return false;
    L8:
        GetGroupInfoByGidRes r6 = (GetGroupInfoByGidRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L25;
        if (Internal.equals(this.theme_name, r6.theme_name) == false) goto L25;
        if (Internal.equals(this.bg_url, r6.bg_url) == false) goto L25;
        if (Internal.equals(this.top_bg, r6.top_bg) == false) goto L25;
        if (Internal.equals(this.bottom_bg, r6.bottom_bg) == false) goto L25;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.theme_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.theme_name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.bg_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.top_bg;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.bottom_bg;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.avatar;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L33:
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
        r0.theme_id = this.theme_id;
        r0.theme_name = this.theme_name;
        r0.bg_url = this.bg_url;
        r0.top_bg = this.top_bg;
        r0.bottom_bg = this.bottom_bg;
        r0.avatar = this.avatar;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
