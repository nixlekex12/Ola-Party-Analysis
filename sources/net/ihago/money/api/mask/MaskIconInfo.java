package net.ihago.money.api.mask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MaskIconInfo extends AndroidMessage<MaskIconInfo, Builder> {
    public static final ProtoAdapter<MaskIconInfo> ADAPTER = null;
    public static final Parcelable.Creator<MaskIconInfo> CREATOR = null;
    public static final String DEFAULT_DYNAMIC_THUMB = "";
    public static final String DEFAULT_EXPAND_JSON = "";
    public static final Integer DEFAULT_ID = null;
    public static final String DEFAULT_MATERIAL_LEVEL = "";
    public static final String DEFAULT_MD5 = "";
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_OPERATION_TYPE = "";
    public static final EMaskPrivilegeType DEFAULT_PRIVILEGE_TYPE = null;
    public static final String DEFAULT_RECOMMEND_PIC = "";
    public static final String DEFAULT_RESOURCE_TYPE = "";
    public static final String DEFAULT_THUMB = "";
    public static final Integer DEFAULT_TIME_LEFT = null;
    public static final String DEFAULT_TIP = "";
    public static final String DEFAULT_TOPIC_NAME = "";
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _privilege_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String dynamic_thumb;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String expand_json;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String material_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String operation_type;

    @WireField(adapter = "net.ihago.money.api.mask.EMaskPrivilegeType#ADAPTER", tag = 15)
    public final EMaskPrivilegeType privilege_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String recommend_pic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String resource_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String thumb;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer time_left;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String tip;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String topic_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String url;

    public static final class Builder extends Message.Builder<MaskIconInfo, Builder> {
        private int _privilege_type_value;
        public String dynamic_thumb;
        public String expand_json;
        public int id;
        public String material_level;
        public String md5;
        public String name;
        public String operation_type;
        public EMaskPrivilegeType privilege_type;
        public String recommend_pic;
        public String resource_type;
        public String thumb;
        public int time_left;
        public String tip;
        public String topic_name;
        public String url;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._privilege_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MaskIconInfo build() {
            return new MaskIconInfo(Integer.valueOf(this.id), this.operation_type, this.name, this.material_level, this.md5, this.tip, this.thumb, this.dynamic_thumb, this.url, this.recommend_pic, this.topic_name, this.resource_type, this.expand_json, Integer.valueOf(this.time_left), this.privilege_type, this._privilege_type_value, super.buildUnknownFields());
        }

        public Builder dynamic_thumb(String r1) {
            this.dynamic_thumb = r1;
            return this;
        }

        public Builder expand_json(String r1) {
            this.expand_json = r1;
            return this;
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder material_level(String r1) {
            this.material_level = r1;
            return this;
        }

        public Builder md5(String r1) {
            this.md5 = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder operation_type(String r1) {
            this.operation_type = r1;
            return this;
        }

        public Builder privilege_type(EMaskPrivilegeType r2) {
            this.privilege_type = r2;
            if (r2 == EMaskPrivilegeType.UNRECOGNIZED) goto L5;
            this._privilege_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder recommend_pic(String r1) {
            this.recommend_pic = r1;
            return this;
        }

        public Builder resource_type(String r1) {
            this.resource_type = r1;
            return this;
        }

        public Builder thumb(String r1) {
            this.thumb = r1;
            return this;
        }

        public Builder time_left(Integer r1) {
            this.time_left = r1.intValue();
            return this;
        }

        public Builder tip(String r1) {
            this.tip = r1;
            return this;
        }

        public Builder topic_name(String r1) {
            this.topic_name = r1;
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MaskIconInfo> r0 = ProtoAdapter.newMessageAdapter(MaskIconInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
        DEFAULT_TIME_LEFT = 0;
        DEFAULT_PRIVILEGE_TYPE = EMaskPrivilegeType.PrivilegeDefault;
    }

    public MaskIconInfo(Integer r19, String r20, String r21, String r22, String r23, String r24, String r25, String r26, String r27, String r28, String r29, String r30, String r31, Integer r32, EMaskPrivilegeType r33, int r34) {
        this(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, ByteString.EMPTY);
    }

    public MaskIconInfo(Integer r4, String r5, String r6, String r7, String r8, String r9, String r10, String r11, String r12, String r13, String r14, String r15, String r16, Integer r17, EMaskPrivilegeType r18, int r19, ByteString r20) {
        super(ADAPTER, r20);
        DEFAULT_PRIVILEGE_TYPE.getValue();
        this.id = r4;
        this.operation_type = r5;
        this.name = r6;
        this.material_level = r7;
        this.md5 = r8;
        this.tip = r9;
        this.thumb = r10;
        this.dynamic_thumb = r11;
        this.url = r12;
        this.recommend_pic = r13;
        this.topic_name = r14;
        this.resource_type = r15;
        this.expand_json = r16;
        this.time_left = r17;
        this.privilege_type = r18;
        this._privilege_type_value = r19;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MaskIconInfo) == true) goto L8;
        return false;
    L8:
        MaskIconInfo r6 = (MaskIconInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L43:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L43;
        if (Internal.equals(this.operation_type, r6.operation_type) == false) goto L43;
        if (Internal.equals(this.name, r6.name) == false) goto L43;
        if (Internal.equals(this.material_level, r6.material_level) == false) goto L43;
        if (Internal.equals(this.md5, r6.md5) == false) goto L43;
        if (Internal.equals(this.tip, r6.tip) == false) goto L43;
        if (Internal.equals(this.thumb, r6.thumb) == false) goto L43;
        if (Internal.equals(this.dynamic_thumb, r6.dynamic_thumb) == false) goto L43;
        if (Internal.equals(this.url, r6.url) == false) goto L43;
        if (Internal.equals(this.recommend_pic, r6.recommend_pic) == false) goto L43;
        if (Internal.equals(this.topic_name, r6.topic_name) == false) goto L43;
        if (Internal.equals(this.resource_type, r6.resource_type) == false) goto L43;
        if (Internal.equals(this.expand_json, r6.expand_json) == false) goto L43;
        if (Internal.equals(this.time_left, r6.time_left) == false) goto L43;
        if (Internal.equals(this.privilege_type, r6.privilege_type) == false) goto L43;
        if (Internal.equals(Integer.valueOf(this._privilege_type_value), Integer.valueOf(r6._privilege_type_value)) == false) goto L43;
        return true;
    }

    public final int getPrivilege_typeValue() {
        return this._privilege_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L65;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.operation_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.material_level;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.md5;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.tip;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.thumb;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.dynamic_thumb;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.url;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.recommend_pic;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.topic_name;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.resource_type;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.expand_json;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Integer r42 = this.time_left;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        EMaskPrivilegeType r45 = this.privilege_type;
        if (r45 == null) goto L63;
        r3 = r45.hashCode();
    L63:
        int r46 = ((r44 + r3) * 37) + this._privilege_type_value;
        this.hashCode = r46;
        return r46;
    L59:
        r43 = 0;
        goto L60
    L55:
        r40 = 0;
        goto L56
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
    L65:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id.intValue();
        r0.operation_type = this.operation_type;
        r0.name = this.name;
        r0.material_level = this.material_level;
        r0.md5 = this.md5;
        r0.tip = this.tip;
        r0.thumb = this.thumb;
        r0.dynamic_thumb = this.dynamic_thumb;
        r0.url = this.url;
        r0.recommend_pic = this.recommend_pic;
        r0.topic_name = this.topic_name;
        r0.resource_type = this.resource_type;
        r0.expand_json = this.expand_json;
        r0.time_left = this.time_left.intValue();
        r0.privilege_type = this.privilege_type;
        Builder.access$002(r0, this._privilege_type_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
