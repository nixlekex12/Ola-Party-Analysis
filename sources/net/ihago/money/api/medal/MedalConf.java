package net.ihago.money.api.medal;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MedalConf extends AndroidMessage<MedalConf, Builder> {
    public static final ProtoAdapter<MedalConf> ADAPTER = null;
    public static final Parcelable.Creator<MedalConf> CREATOR = null;
    public static final String DEFAULT_BIG_URL = "";
    public static final ExpireType DEFAULT_EXPIRE_TYPE = null;
    public static final String DEFAULT_GRAY_URL = "";
    public static final Integer DEFAULT_HEIGHT = null;
    public static final Integer DEFAULT_ID = null;
    public static final Location DEFAULT_LOCATION = null;
    public static final MedalType DEFAULT_MEDAL_TYPE = null;
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_URI = "";
    public static final String DEFAULT_URL = "";
    public static final Integer DEFAULT_VALID_SECS = null;
    public static final Integer DEFAULT_WIDTH = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _expire_type_value;
    private int _location_value;
    private int _medal_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String big_url;

    @WireField(adapter = "net.ihago.money.api.medal.ExpireType#ADAPTER", tag = 8)
    public final ExpireType expire_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String gray_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer id;

    @WireField(adapter = "net.ihago.money.api.medal.Location#ADAPTER", tag = 9)
    public final Location location;

    @WireField(adapter = "net.ihago.money.api.medal.MedalType#ADAPTER", tag = 2)
    public final MedalType medal_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String name;

    @WireField(adapter = "net.ihago.money.api.medal.Resource#ADAPTER", label = WireField.Label.REPEATED, tag = 15)
    public final List<Resource> resources;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String uri;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer valid_secs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer width;

    public static final class Builder extends Message.Builder<MedalConf, Builder> {
        private int _expire_type_value;
        private int _location_value;
        private int _medal_type_value;
        public String big_url;
        public ExpireType expire_type;
        public String gray_url;
        public int height;
        public int id;
        public Location location;
        public MedalType medal_type;
        public String name;
        public List<Resource> resources;
        public String uri;
        public String url;
        public int valid_secs;
        public int width;

        public Builder() {
            this.resources = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._medal_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._expire_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$202(Builder r0, int r1) {
            r0._location_value = r1;
            return r1;
        }

        public Builder big_url(String r1) {
            this.big_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MedalConf build() {
            return new MedalConf(Integer.valueOf(this.id), this.medal_type, this._medal_type_value, Integer.valueOf(this.valid_secs), this.url, Integer.valueOf(this.height), Integer.valueOf(this.width), this.uri, this.expire_type, this._expire_type_value, this.location, this._location_value, this.gray_url, this.big_url, this.name, this.resources, super.buildUnknownFields());
        }

        public Builder expire_type(ExpireType r2) {
            this.expire_type = r2;
            if (r2 == ExpireType.UNRECOGNIZED) goto L5;
            this._expire_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder gray_url(String r1) {
            this.gray_url = r1;
            return this;
        }

        public Builder height(Integer r1) {
            this.height = r1.intValue();
            return this;
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder location(Location r2) {
            this.location = r2;
            if (r2 == Location.UNRECOGNIZED) goto L5;
            this._location_value = r2.getValue();
        L5:
            return this;
        }

        public Builder medal_type(MedalType r2) {
            this.medal_type = r2;
            if (r2 == MedalType.UNRECOGNIZED) goto L5;
            this._medal_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder resources(List<Resource> r1) {
            Internal.checkElementsNotNull(r1);
            this.resources = r1;
            return this;
        }

        public Builder uri(String r1) {
            this.uri = r1;
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }

        public Builder valid_secs(Integer r1) {
            this.valid_secs = r1.intValue();
            return this;
        }

        public Builder width(Integer r1) {
            this.width = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MedalConf> r0 = ProtoAdapter.newMessageAdapter(MedalConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
        DEFAULT_MEDAL_TYPE = MedalType.NONE;
        DEFAULT_VALID_SECS = 0;
        DEFAULT_HEIGHT = 0;
        DEFAULT_WIDTH = 0;
        DEFAULT_EXPIRE_TYPE = ExpireType.ExpireTypeNone;
        DEFAULT_LOCATION = Location.LocationNone;
    }

    public MedalConf(Integer r19, MedalType r20, int r21, Integer r22, String r23, Integer r24, Integer r25, String r26, ExpireType r27, int r28, Location r29, int r30, String r31, String r32, String r33, List<Resource> r34) {
        this(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, ByteString.EMPTY);
    }

    public MedalConf(Integer r4, MedalType r5, int r6, Integer r7, String r8, Integer r9, Integer r10, String r11, ExpireType r12, int r13, Location r14, int r15, String r16, String r17, String r18, List<Resource> r19, ByteString r20) {
        super(ADAPTER, r20);
        this._medal_type_value = DEFAULT_MEDAL_TYPE.getValue();
        this._expire_type_value = DEFAULT_EXPIRE_TYPE.getValue();
        DEFAULT_LOCATION.getValue();
        this.id = r4;
        this.medal_type = r5;
        this._medal_type_value = r6;
        this.valid_secs = r7;
        this.url = r8;
        this.height = r9;
        this.width = r10;
        this.uri = r11;
        this.expire_type = r12;
        this._expire_type_value = r13;
        this.location = r14;
        this._location_value = r15;
        this.gray_url = r16;
        this.big_url = r17;
        this.name = r18;
        this.resources = Internal.immutableCopyOf("resources", r19);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MedalConf) == true) goto L8;
        return false;
    L8:
        MedalConf r6 = (MedalConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L43:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L43;
        if (Internal.equals(this.medal_type, r6.medal_type) == false) goto L43;
        if (Internal.equals(Integer.valueOf(this._medal_type_value), Integer.valueOf(r6._medal_type_value)) == false) goto L43;
        if (Internal.equals(this.valid_secs, r6.valid_secs) == false) goto L43;
        if (Internal.equals(this.url, r6.url) == false) goto L43;
        if (Internal.equals(this.height, r6.height) == false) goto L43;
        if (Internal.equals(this.width, r6.width) == false) goto L43;
        if (Internal.equals(this.uri, r6.uri) == false) goto L43;
        if (Internal.equals(this.expire_type, r6.expire_type) == false) goto L43;
        if (Internal.equals(Integer.valueOf(this._expire_type_value), Integer.valueOf(r6._expire_type_value)) == false) goto L43;
        if (Internal.equals(this.location, r6.location) == false) goto L43;
        if (Internal.equals(Integer.valueOf(this._location_value), Integer.valueOf(r6._location_value)) == false) goto L43;
        if (Internal.equals(this.gray_url, r6.gray_url) == false) goto L43;
        if (Internal.equals(this.big_url, r6.big_url) == false) goto L43;
        if (Internal.equals(this.name, r6.name) == false) goto L43;
        if (this.resources.equals(r6.resources) == false) goto L43;
        return true;
    }

    public final int getExpire_typeValue() {
        return this._expire_type_value;
    }

    public final int getLocationValue() {
        return this._location_value;
    }

    public final int getMedal_typeValue() {
        return this._medal_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        MedalType r6 = this.medal_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._medal_type_value) * 37;
        Integer r9 = this.valid_secs;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.height;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.width;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.uri;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        ExpireType r24 = this.expire_type;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this._expire_type_value) * 37;
        Location r27 = this.location;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (((r26 + r28) * 37) + this._location_value) * 37;
        String r30 = this.gray_url;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.big_url;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.name;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = ((r35 + r3) * 37) + this.resources.hashCode();
        this.hashCode = r37;
        return r37;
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
    L53:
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
        r0.medal_type = this.medal_type;
        Builder.access$002(r0, this._medal_type_value);
        r0.valid_secs = this.valid_secs.intValue();
        r0.url = this.url;
        r0.height = this.height.intValue();
        r0.width = this.width.intValue();
        r0.uri = this.uri;
        r0.expire_type = this.expire_type;
        Builder.access$102(r0, this._expire_type_value);
        r0.location = this.location;
        Builder.access$202(r0, this._location_value);
        r0.gray_url = this.gray_url;
        r0.big_url = this.big_url;
        r0.name = this.name;
        r0.resources = Internal.copyOf(this.resources);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
