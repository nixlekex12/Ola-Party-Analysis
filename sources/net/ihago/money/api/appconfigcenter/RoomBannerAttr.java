package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomBannerAttr extends AndroidMessage<RoomBannerAttr, Builder> {
    public static final ProtoAdapter<RoomBannerAttr> ADAPTER = null;
    public static final Parcelable.Creator<RoomBannerAttr> CREATOR = null;
    public static final String DEFAULT_APP_ID = "";
    public static final String DEFAULT_COUNTRY = "";
    public static final Long DEFAULT_END_TIME = null;
    public static final Integer DEFAULT_ID = null;
    public static final String DEFAULT_IMG = "";
    public static final String DEFAULT_LANGUAGE = "";
    public static final OsType DEFAULT_OS_TYPE = null;
    public static final Long DEFAULT_START_TIME = null;
    public static final Integer DEFAULT_TAB_ID = null;
    public static final Integer DEFAULT_TAB_POSITION = null;
    public static final String DEFAULT_URL = "";
    public static final String DEFAULT_VERSIONS = "";
    public static final Integer DEFAULT_WEIGHT = null;
    public static final String DEFAULT_ZONE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _os_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String app_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String img;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String language;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.OsType#ADAPTER", tag = 2)
    public final OsType os_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long start_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer tab_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public final Integer tab_position;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String versions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer weight;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String zone;

    public static final class Builder extends Message.Builder<RoomBannerAttr, Builder> {
        private int _os_type_value;
        public String app_id;
        public String country;
        public long end_time;
        public int id;
        public String img;
        public String language;
        public OsType os_type;
        public long start_time;
        public int tab_id;
        public int tab_position;
        public String url;
        public String versions;
        public int weight;
        public String zone;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._os_type_value = r1;
            return r1;
        }

        public Builder app_id(String r1) {
            this.app_id = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomBannerAttr build() {
            return new RoomBannerAttr(Integer.valueOf(this.id), this.os_type, this._os_type_value, this.versions, this.zone, this.country, this.language, this.img, this.url, Long.valueOf(this.start_time), Long.valueOf(this.end_time), Integer.valueOf(this.weight), this.app_id, Integer.valueOf(this.tab_id), Integer.valueOf(this.tab_position), super.buildUnknownFields());
        }

        public Builder country(String r1) {
            this.country = r1;
            return this;
        }

        public Builder end_time(Long r3) {
            this.end_time = r3.longValue();
            return this;
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder img(String r1) {
            this.img = r1;
            return this;
        }

        public Builder language(String r1) {
            this.language = r1;
            return this;
        }

        public Builder os_type(OsType r2) {
            this.os_type = r2;
            if (r2 == OsType.UNRECOGNIZED) goto L5;
            this._os_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }

        public Builder tab_id(Integer r1) {
            this.tab_id = r1.intValue();
            return this;
        }

        public Builder tab_position(Integer r1) {
            this.tab_position = r1.intValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }

        public Builder versions(String r1) {
            this.versions = r1;
            return this;
        }

        public Builder weight(Integer r1) {
            this.weight = r1.intValue();
            return this;
        }

        public Builder zone(String r1) {
            this.zone = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RoomBannerAttr> r0 = ProtoAdapter.newMessageAdapter(RoomBannerAttr.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
        DEFAULT_OS_TYPE = OsType.All;
        DEFAULT_START_TIME = 0L;
        DEFAULT_END_TIME = 0L;
        DEFAULT_WEIGHT = 0;
        DEFAULT_TAB_ID = 0;
        DEFAULT_TAB_POSITION = 0;
    }

    public RoomBannerAttr(Integer r18, OsType r19, int r20, String r21, String r22, String r23, String r24, String r25, String r26, Long r27, Long r28, Integer r29, String r30, Integer r31, Integer r32) {
        this(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, ByteString.EMPTY);
    }

    public RoomBannerAttr(Integer r4, OsType r5, int r6, String r7, String r8, String r9, String r10, String r11, String r12, Long r13, Long r14, Integer r15, String r16, Integer r17, Integer r18, ByteString r19) {
        super(ADAPTER, r19);
        DEFAULT_OS_TYPE.getValue();
        this.id = r4;
        this.os_type = r5;
        this._os_type_value = r6;
        this.versions = r7;
        this.zone = r8;
        this.country = r9;
        this.language = r10;
        this.img = r11;
        this.url = r12;
        this.start_time = r13;
        this.end_time = r14;
        this.weight = r15;
        this.app_id = r16;
        this.tab_id = r17;
        this.tab_position = r18;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomBannerAttr) == true) goto L8;
        return false;
    L8:
        RoomBannerAttr r6 = (RoomBannerAttr) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L41:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L41;
        if (Internal.equals(this.os_type, r6.os_type) == false) goto L41;
        if (Internal.equals(Integer.valueOf(this._os_type_value), Integer.valueOf(r6._os_type_value)) == false) goto L41;
        if (Internal.equals(this.versions, r6.versions) == false) goto L41;
        if (Internal.equals(this.zone, r6.zone) == false) goto L41;
        if (Internal.equals(this.country, r6.country) == false) goto L41;
        if (Internal.equals(this.language, r6.language) == false) goto L41;
        if (Internal.equals(this.img, r6.img) == false) goto L41;
        if (Internal.equals(this.url, r6.url) == false) goto L41;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L41;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L41;
        if (Internal.equals(this.weight, r6.weight) == false) goto L41;
        if (Internal.equals(this.app_id, r6.app_id) == false) goto L41;
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L41;
        if (Internal.equals(this.tab_position, r6.tab_position) == false) goto L41;
        return true;
    }

    public final int getOs_typeValue() {
        return this._os_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L61;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        OsType r6 = this.os_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._os_type_value) * 37;
        String r9 = this.versions;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.zone;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.country;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.language;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.img;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.url;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.start_time;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.end_time;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.weight;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.app_id;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Integer r39 = this.tab_id;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Integer r42 = this.tab_position;
        if (r42 == null) goto L59;
        r3 = r42.hashCode();
    L59:
        int r43 = r41 + r3;
        this.hashCode = r43;
        return r43;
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
    L61:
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
        r0.os_type = this.os_type;
        Builder.access$002(r0, this._os_type_value);
        r0.versions = this.versions;
        r0.zone = this.zone;
        r0.country = this.country;
        r0.language = this.language;
        r0.img = this.img;
        r0.url = this.url;
        r0.start_time = this.start_time.longValue();
        r0.end_time = this.end_time.longValue();
        r0.weight = this.weight.intValue();
        r0.app_id = this.app_id;
        r0.tab_id = this.tab_id.intValue();
        r0.tab_position = this.tab_position.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
