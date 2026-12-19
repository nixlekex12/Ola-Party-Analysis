package net.ihago.money.api.roommsg;

import android.os.Parcelable;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MuchMsgItem extends AndroidMessage<MuchMsgItem, Builder> {
    public static final ProtoAdapter<MuchMsgItem> ADAPTER = null;
    public static final Parcelable.Creator<MuchMsgItem> CREATOR = null;
    public static final String DEFAULT_ACTIVITY_ID = "";
    public static final String DEFAULT_BG_COLOR = "";
    public static final String DEFAULT_BG_URL = "";
    public static final String DEFAULT_BTN_ICON = "";
    public static final String DEFAULT_BTN_MSG = "";
    public static final String DEFAULT_BTN_URL = "";
    public static final String DEFAULT_ICON_URL = "";
    public static final String DEFAULT_MSG_ID = "";
    public static final String DEFAULT_SENDER_AVATAR = "";
    public static final Long DEFAULT_SENDER_UID = null;
    public static final Long DEFAULT_STAY_SECOND = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 30)
    public final String activity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = BuildConfig.VERSION_CODE)
    public final String bg_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> body_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 41)
    public final String btn_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String btn_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String btn_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final String msg_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 50)
    public final List<String> reply_body_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String sender_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long sender_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long stay_second;

    public static final class Builder extends Message.Builder<MuchMsgItem, Builder> {
        public String activity_id;
        public String bg_color;
        public String bg_url;
        public List<String> body_msg;
        public String btn_icon;
        public String btn_msg;
        public String btn_url;
        public String icon_url;
        public String msg_id;
        public List<String> reply_body_msg;
        public String sender_avatar;
        public long sender_uid;
        public long stay_second;

        public Builder() {
            this.body_msg = Internal.newMutableList();
            this.reply_body_msg = Internal.newMutableList();
        }

        public Builder activity_id(String r1) {
            this.activity_id = r1;
            return this;
        }

        public Builder bg_color(String r1) {
            this.bg_color = r1;
            return this;
        }

        public Builder bg_url(String r1) {
            this.bg_url = r1;
            return this;
        }

        public Builder body_msg(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.body_msg = r1;
            return this;
        }

        public Builder btn_icon(String r1) {
            this.btn_icon = r1;
            return this;
        }

        public Builder btn_msg(String r1) {
            this.btn_msg = r1;
            return this;
        }

        public Builder btn_url(String r1) {
            this.btn_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MuchMsgItem build() {
            return new MuchMsgItem(this.sender_avatar, this.body_msg, this.bg_url, this.icon_url, Long.valueOf(this.sender_uid), this.btn_msg, this.btn_url, Long.valueOf(this.stay_second), this.activity_id, this.msg_id, this.bg_color, this.btn_icon, this.reply_body_msg, super.buildUnknownFields());
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder msg_id(String r1) {
            this.msg_id = r1;
            return this;
        }

        public Builder reply_body_msg(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.reply_body_msg = r1;
            return this;
        }

        public Builder sender_avatar(String r1) {
            this.sender_avatar = r1;
            return this;
        }

        public Builder sender_uid(Long r3) {
            this.sender_uid = r3.longValue();
            return this;
        }

        public Builder stay_second(Long r3) {
            this.stay_second = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MuchMsgItem> r0 = ProtoAdapter.newMessageAdapter(MuchMsgItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SENDER_UID = 0L;
        DEFAULT_STAY_SECOND = 0L;
    }

    public MuchMsgItem(String r16, List<String> r17, String r18, String r19, Long r20, String r21, String r22, Long r23, String r24, String r25, String r26, String r27, List<String> r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public MuchMsgItem(String r2, List<String> r3, String r4, String r5, Long r6, String r7, String r8, Long r9, String r10, String r11, String r12, String r13, List<String> r14, ByteString r15) {
        super(ADAPTER, r15);
        this.sender_avatar = r2;
        this.body_msg = Internal.immutableCopyOf("body_msg", r3);
        this.bg_url = r4;
        this.icon_url = r5;
        this.sender_uid = r6;
        this.btn_msg = r7;
        this.btn_url = r8;
        this.stay_second = r9;
        this.activity_id = r10;
        this.msg_id = r11;
        this.bg_color = r12;
        this.btn_icon = r13;
        this.reply_body_msg = Internal.immutableCopyOf("reply_body_msg", r14);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MuchMsgItem) == true) goto L8;
        return false;
    L8:
        MuchMsgItem r6 = (MuchMsgItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.sender_avatar, r6.sender_avatar) == false) goto L37;
        if (this.body_msg.equals(r6.body_msg) == false) goto L37;
        if (Internal.equals(this.bg_url, r6.bg_url) == false) goto L37;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L37;
        if (Internal.equals(this.sender_uid, r6.sender_uid) == false) goto L37;
        if (Internal.equals(this.btn_msg, r6.btn_msg) == false) goto L37;
        if (Internal.equals(this.btn_url, r6.btn_url) == false) goto L37;
        if (Internal.equals(this.stay_second, r6.stay_second) == false) goto L37;
        if (Internal.equals(this.activity_id, r6.activity_id) == false) goto L37;
        if (Internal.equals(this.msg_id, r6.msg_id) == false) goto L37;
        if (Internal.equals(this.bg_color, r6.bg_color) == false) goto L37;
        if (Internal.equals(this.btn_icon, r6.btn_icon) == false) goto L37;
        if (this.reply_body_msg.equals(r6.reply_body_msg) == false) goto L37;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.sender_avatar;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.body_msg.hashCode()) * 37;
        String r6 = this.bg_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.icon_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.sender_uid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.btn_msg;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.btn_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.stay_second;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.activity_id;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.msg_id;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.bg_color;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.btn_icon;
        if (r33 == null) goto L47;
        r3 = r33.hashCode();
    L47:
        int r34 = ((r32 + r3) * 37) + this.reply_body_msg.hashCode();
        this.hashCode = r34;
        return r34;
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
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
    L49:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sender_avatar = this.sender_avatar;
        r0.body_msg = Internal.copyOf(this.body_msg);
        r0.bg_url = this.bg_url;
        r0.icon_url = this.icon_url;
        r0.sender_uid = this.sender_uid.longValue();
        r0.btn_msg = this.btn_msg;
        r0.btn_url = this.btn_url;
        r0.stay_second = this.stay_second.longValue();
        r0.activity_id = this.activity_id;
        r0.msg_id = this.msg_id;
        r0.bg_color = this.bg_color;
        r0.btn_icon = this.btn_icon;
        r0.reply_body_msg = Internal.copyOf(this.reply_body_msg);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
