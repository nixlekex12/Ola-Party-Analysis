package net.ihago.money.api.floatingwindow;

import android.os.Parcelable;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes11.dex */
public final class MsgItem extends AndroidMessage<MsgItem, Builder> {
    public static final ProtoAdapter<MsgItem> ADAPTER = null;
    public static final Parcelable.Creator<MsgItem> CREATOR = null;
    public static final Integer DEFAULT_ACT_TYPE = null;
    public static final String DEFAULT_BG_URL = "";
    public static final EBodyType DEFAULT_BODY_TYPE = null;
    public static final String DEFAULT_BODY_URL = "";
    public static final String DEFAULT_FROM_SNAME = "";
    public static final String DEFAULT_GAME_ID = "";
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_MSG_ID = "";
    public static final EOriginType DEFAULT_ORIGIN = null;
    public static final String DEFAULT_ROOM_MSG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _body_type_value;
    private int _origin_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = TJ.FLAG_FORCESSE2)
    public final Integer act_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String bg_url;

    @WireField(adapter = "net.ihago.money.api.floatingwindow.EBodyType#ADAPTER", tag = 2)
    public final EBodyType body_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String body_url;

    @WireField(adapter = "net.ihago.money.api.floatingwindow.MsgText#ADAPTER", tag = 21)
    public final MsgText content;

    @WireField(adapter = "net.ihago.money.api.floatingwindow.CountDownItem#ADAPTER", tag = 10)
    public final CountDownItem count_down;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 30)
    public final String from_sname;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 33)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final String msg_id;

    @WireField(adapter = "net.ihago.money.api.floatingwindow.EOriginType#ADAPTER", tag = 5)
    public final EOriginType origin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = BuildConfig.VERSION_CODE)
    public final String room_msg;

    @WireField(adapter = "net.ihago.money.api.floatingwindow.MsgText#ADAPTER", tag = 20)
    public final MsgText title;

    public static final class Builder extends Message.Builder<MsgItem, Builder> {
        private int _body_type_value;
        private int _origin_value;
        public int act_type;
        public String bg_url;
        public EBodyType body_type;
        public String body_url;
        public MsgText content;
        public CountDownItem count_down;
        public String from_sname;
        public String game_id;
        public String jump_url;
        public String msg_id;
        public EOriginType origin;
        public String room_msg;
        public MsgText title;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._body_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._origin_value = r1;
            return r1;
        }

        public Builder act_type(Integer r1) {
            this.act_type = r1.intValue();
            return this;
        }

        public Builder bg_url(String r1) {
            this.bg_url = r1;
            return this;
        }

        public Builder body_type(EBodyType r2) {
            this.body_type = r2;
            if (r2 == EBodyType.UNRECOGNIZED) goto L5;
            this._body_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder body_url(String r1) {
            this.body_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MsgItem build() {
            return new MsgItem(this.bg_url, this.body_type, this._body_type_value, this.body_url, this.jump_url, this.origin, this._origin_value, this.count_down, this.title, this.content, this.from_sname, this.msg_id, Integer.valueOf(this.act_type), this.game_id, this.room_msg, super.buildUnknownFields());
        }

        public Builder content(MsgText r1) {
            this.content = r1;
            return this;
        }

        public Builder count_down(CountDownItem r1) {
            this.count_down = r1;
            return this;
        }

        public Builder from_sname(String r1) {
            this.from_sname = r1;
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder msg_id(String r1) {
            this.msg_id = r1;
            return this;
        }

        public Builder origin(EOriginType r2) {
            this.origin = r2;
            if (r2 == EOriginType.UNRECOGNIZED) goto L5;
            this._origin_value = r2.getValue();
        L5:
            return this;
        }

        public Builder room_msg(String r1) {
            this.room_msg = r1;
            return this;
        }

        public Builder title(MsgText r1) {
            this.title = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MsgItem> r0 = ProtoAdapter.newMessageAdapter(MsgItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BODY_TYPE = EBodyType.EBodyTypePic;
        DEFAULT_ORIGIN = EOriginType.EOriginTypeAct;
        DEFAULT_ACT_TYPE = 0;
    }

    public MsgItem(String r18, EBodyType r19, int r20, String r21, String r22, EOriginType r23, int r24, CountDownItem r25, MsgText r26, MsgText r27, String r28, String r29, Integer r30, String r31, String r32) {
        this(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, ByteString.EMPTY);
    }

    public MsgItem(String r4, EBodyType r5, int r6, String r7, String r8, EOriginType r9, int r10, CountDownItem r11, MsgText r12, MsgText r13, String r14, String r15, Integer r16, String r17, String r18, ByteString r19) {
        super(ADAPTER, r19);
        this._body_type_value = DEFAULT_BODY_TYPE.getValue();
        DEFAULT_ORIGIN.getValue();
        this.bg_url = r4;
        this.body_type = r5;
        this._body_type_value = r6;
        this.body_url = r7;
        this.jump_url = r8;
        this.origin = r9;
        this._origin_value = r10;
        this.count_down = r11;
        this.title = r12;
        this.content = r13;
        this.from_sname = r14;
        this.msg_id = r15;
        this.act_type = r16;
        this.game_id = r17;
        this.room_msg = r18;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MsgItem) == true) goto L8;
        return false;
    L8:
        MsgItem r6 = (MsgItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L41:
        return false;
    L11:
        if (Internal.equals(this.bg_url, r6.bg_url) == false) goto L41;
        if (Internal.equals(this.body_type, r6.body_type) == false) goto L41;
        if (Internal.equals(Integer.valueOf(this._body_type_value), Integer.valueOf(r6._body_type_value)) == false) goto L41;
        if (Internal.equals(this.body_url, r6.body_url) == false) goto L41;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L41;
        if (Internal.equals(this.origin, r6.origin) == false) goto L41;
        if (Internal.equals(Integer.valueOf(this._origin_value), Integer.valueOf(r6._origin_value)) == false) goto L41;
        if (Internal.equals(this.count_down, r6.count_down) == false) goto L41;
        if (Internal.equals(this.title, r6.title) == false) goto L41;
        if (Internal.equals(this.content, r6.content) == false) goto L41;
        if (Internal.equals(this.from_sname, r6.from_sname) == false) goto L41;
        if (Internal.equals(this.msg_id, r6.msg_id) == false) goto L41;
        if (Internal.equals(this.act_type, r6.act_type) == false) goto L41;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L41;
        if (Internal.equals(this.room_msg, r6.room_msg) == false) goto L41;
        return true;
    }

    public final int getBody_typeValue() {
        return this._body_type_value;
    }

    public final int getOriginValue() {
        return this._origin_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.bg_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        EBodyType r6 = this.body_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._body_type_value) * 37;
        String r9 = this.body_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.jump_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        EOriginType r15 = this.origin;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this._origin_value) * 37;
        CountDownItem r18 = this.count_down;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        MsgText r21 = this.title;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        MsgText r24 = this.content;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.from_sname;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.msg_id;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.act_type;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.game_id;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.room_msg;
        if (r39 == null) goto L55;
        r3 = r39.hashCode();
    L55:
        int r40 = r38 + r3;
        this.hashCode = r40;
        return r40;
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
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
    L57:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.bg_url = this.bg_url;
        r0.body_type = this.body_type;
        Builder.access$002(r0, this._body_type_value);
        r0.body_url = this.body_url;
        r0.jump_url = this.jump_url;
        r0.origin = this.origin;
        Builder.access$102(r0, this._origin_value);
        r0.count_down = this.count_down;
        r0.title = this.title;
        r0.content = this.content;
        r0.from_sname = this.from_sname;
        r0.msg_id = this.msg_id;
        r0.act_type = this.act_type.intValue();
        r0.game_id = this.game_id;
        r0.room_msg = this.room_msg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
