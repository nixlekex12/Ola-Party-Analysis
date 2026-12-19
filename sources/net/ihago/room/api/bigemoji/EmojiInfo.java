package net.ihago.room.api.bigemoji;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes11.dex */
public final class EmojiInfo extends AndroidMessage<EmojiInfo, Builder> {
    public static final ProtoAdapter<EmojiInfo> ADAPTER = null;
    public static final Parcelable.Creator<EmojiInfo> CREATOR = null;
    public static final Boolean DEFAULT_AVAILABLE = null;
    public static final Long DEFAULT_BANNED = null;
    public static final Integer DEFAULT_CASE_ = null;
    public static final Boolean DEFAULT_COLD = null;
    public static final Long DEFAULT_END_TIME = null;
    public static final String DEFAULT_ID = "";
    public static final Boolean DEFAULT_IS_OFFLINE = null;
    public static final String DEFAULT_MD5 = "";
    public static final String DEFAULT_NAME = "";
    public static final Boolean DEFAULT_SETTLE = null;
    public static final String DEFAULT_SVGA_URL = "";
    public static final Long DEFAULT_TAB_ID = null;
    public static final Integer DEFAULT_TAB_TYPE = null;
    public static final String DEFAULT_THUMBNAIL = "";
    public static final EEmojiType DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean available;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 34)
    public final Long banned;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Integer case_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean cold;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = TJ.FLAG_FORCESSE2)
    public final Long end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 33)
    public final Boolean is_offline;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "net.ihago.room.api.bigemoji.RandomVal#ADAPTER", label = WireField.Label.REPEATED, tag = 9)
    public final List<RandomVal> random_vals;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean settle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String svga_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long tab_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer tab_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String thumbnail;

    @WireField(adapter = "net.ihago.room.api.bigemoji.EEmojiType#ADAPTER", tag = 10)
    public final EEmojiType type;

    public static final class Builder extends Message.Builder<EmojiInfo, Builder> {
        private int _type_value;
        public boolean available;
        public long banned;
        public int case_;
        public boolean cold;
        public long end_time;
        public String id;
        public boolean is_offline;
        public String md5;
        public String name;
        public List<RandomVal> random_vals;
        public boolean settle;
        public String svga_url;
        public long tab_id;
        public int tab_type;
        public String thumbnail;
        public EEmojiType type;

        public Builder() {
            this.random_vals = Internal.newMutableList();
        }

        static /* synthetic */ int access$000(Builder r0) {
            return r0._type_value;
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        public Builder available(Boolean r1) {
            this.available = r1.booleanValue();
            return this;
        }

        public Builder banned(Long r3) {
            this.banned = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public EmojiInfo build() {
            return new EmojiInfo(this, super.buildUnknownFields());
        }

        public Builder case_(Integer r1) {
            this.case_ = r1.intValue();
            return this;
        }

        public Builder cold(Boolean r1) {
            this.cold = r1.booleanValue();
            return this;
        }

        public Builder end_time(Long r3) {
            this.end_time = r3.longValue();
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder is_offline(Boolean r1) {
            this.is_offline = r1.booleanValue();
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

        public Builder random_vals(List<RandomVal> r1) {
            Internal.checkElementsNotNull(r1);
            this.random_vals = r1;
            return this;
        }

        public Builder settle(Boolean r1) {
            this.settle = r1.booleanValue();
            return this;
        }

        public Builder svga_url(String r1) {
            this.svga_url = r1;
            return this;
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }

        public Builder tab_type(Integer r1) {
            this.tab_type = r1.intValue();
            return this;
        }

        public Builder thumbnail(String r1) {
            this.thumbnail = r1;
            return this;
        }

        public Builder type(EEmojiType r2) {
            this.type = r2;
            if (r2 == EEmojiType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<EmojiInfo> r0 = ProtoAdapter.newMessageAdapter(EmojiInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_AVAILABLE = r1;
        DEFAULT_SETTLE = r1;
        DEFAULT_COLD = r1;
        DEFAULT_TYPE = EEmojiType.EmojiNormal;
        DEFAULT_TAB_TYPE = 0;
        DEFAULT_TAB_ID = 0L;
        DEFAULT_CASE_ = 0;
        DEFAULT_END_TIME = 0L;
        DEFAULT_IS_OFFLINE = r1;
        DEFAULT_BANNED = 0L;
    }

    public EmojiInfo(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this._type_value = DEFAULT_TYPE.getValue();
        this.id = r3.id;
        this.name = r3.name;
        this.thumbnail = r3.thumbnail;
        this.svga_url = r3.svga_url;
        this.md5 = r3.md5;
        this.available = Boolean.valueOf(r3.available);
        this.settle = Boolean.valueOf(r3.settle);
        this.cold = Boolean.valueOf(r3.cold);
        this.random_vals = Internal.immutableCopyOf("random_vals", r3.random_vals);
        this.type = r3.type;
        this._type_value = Builder.access$000(r3);
        this.tab_type = Integer.valueOf(r3.tab_type);
        this.tab_id = Long.valueOf(r3.tab_id);
        this.case_ = Integer.valueOf(r3.case_);
        this.end_time = Long.valueOf(r3.end_time);
        this.is_offline = Boolean.valueOf(r3.is_offline);
        this.banned = Long.valueOf(r3.banned);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof EmojiInfo) == true) goto L8;
        return false;
    L8:
        EmojiInfo r6 = (EmojiInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L45:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L45;
        if (Internal.equals(this.name, r6.name) == false) goto L45;
        if (Internal.equals(this.thumbnail, r6.thumbnail) == false) goto L45;
        if (Internal.equals(this.svga_url, r6.svga_url) == false) goto L45;
        if (Internal.equals(this.md5, r6.md5) == false) goto L45;
        if (Internal.equals(this.available, r6.available) == false) goto L45;
        if (Internal.equals(this.settle, r6.settle) == false) goto L45;
        if (Internal.equals(this.cold, r6.cold) == false) goto L45;
        if (this.random_vals.equals(r6.random_vals) == false) goto L45;
        if (Internal.equals(this.type, r6.type) == false) goto L45;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L45;
        if (Internal.equals(this.tab_type, r6.tab_type) == false) goto L45;
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L45;
        if (Internal.equals(this.case_, r6.case_) == false) goto L45;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L45;
        if (Internal.equals(this.is_offline, r6.is_offline) == false) goto L45;
        if (Internal.equals(this.banned, r6.banned) == false) goto L45;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L65;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.thumbnail;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.svga_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.md5;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.available;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.settle;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.cold;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this.random_vals.hashCode()) * 37;
        EEmojiType r27 = this.type;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (((r26 + r28) * 37) + this._type_value) * 37;
        Integer r30 = this.tab_type;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.tab_id;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.case_;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.end_time;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Boolean r42 = this.is_offline;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Long r45 = this.banned;
        if (r45 == null) goto L63;
        r3 = r45.hashCode();
    L63:
        int r46 = r44 + r3;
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
        r0.id = this.id;
        r0.name = this.name;
        r0.thumbnail = this.thumbnail;
        r0.svga_url = this.svga_url;
        r0.md5 = this.md5;
        r0.available = this.available.booleanValue();
        r0.settle = this.settle.booleanValue();
        r0.cold = this.cold.booleanValue();
        r0.random_vals = Internal.copyOf(this.random_vals);
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.tab_type = this.tab_type.intValue();
        r0.tab_id = this.tab_id.longValue();
        r0.case_ = this.case_.intValue();
        r0.end_time = this.end_time.longValue();
        r0.is_offline = this.is_offline.booleanValue();
        r0.banned = this.banned.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
