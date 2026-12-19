package net.ihago.ktv.api.search;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Singer extends AndroidMessage<Singer, Builder> {
    public static final ProtoAdapter<Singer> ADAPTER = null;
    public static final Parcelable.Creator<Singer> CREATOR = null;
    public static final String DEFAULT_AVATAR_URL = "";
    public static final AwardClass DEFAULT_AWARD = null;
    public static final String DEFAULT_LETTER_OF_FIRST_CHAR = "";
    public static final SingerArea DEFAULT_SINGER_AREA = null;
    public static final Long DEFAULT_SINGER_ID = null;
    public static final Language DEFAULT_SINGER_LANG = null;
    public static final String DEFAULT_SINGER_NAME = "";
    public static final SingerType DEFAULT_SINGER_TYPE = null;
    public static final Long DEFAULT_YEAR_OF_BIRTH = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _award_value;
    private int _singer_area_value;
    private int _singer_lang_value;
    private int _singer_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String avatar_url;

    @WireField(adapter = "net.ihago.ktv.api.search.AwardClass#ADAPTER", tag = 8)
    public final AwardClass award;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String letter_of_first_char;

    @WireField(adapter = "net.ihago.ktv.api.search.SingerArea#ADAPTER", tag = 5)
    public final SingerArea singer_area;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long singer_id;

    @WireField(adapter = "net.ihago.ktv.api.search.Language#ADAPTER", tag = 6)
    public final Language singer_lang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String singer_name;

    @WireField(adapter = "net.ihago.ktv.api.search.SingerType#ADAPTER", tag = 4)
    public final SingerType singer_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long year_of_birth;

    public static final class Builder extends Message.Builder<Singer, Builder> {
        private int _award_value;
        private int _singer_area_value;
        private int _singer_lang_value;
        private int _singer_type_value;
        public String avatar_url;
        public AwardClass award;
        public String letter_of_first_char;
        public SingerArea singer_area;
        public long singer_id;
        public Language singer_lang;
        public String singer_name;
        public SingerType singer_type;
        public long year_of_birth;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._singer_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._singer_area_value = r1;
            return r1;
        }

        static /* synthetic */ int access$202(Builder r0, int r1) {
            r0._singer_lang_value = r1;
            return r1;
        }

        static /* synthetic */ int access$302(Builder r0, int r1) {
            r0._award_value = r1;
            return r1;
        }

        public Builder avatar_url(String r1) {
            this.avatar_url = r1;
            return this;
        }

        public Builder award(AwardClass r2) {
            this.award = r2;
            if (r2 == AwardClass.UNRECOGNIZED) goto L5;
            this._award_value = r2.getValue();
        L5:
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Singer build() {
            return new Singer(Long.valueOf(this.singer_id), this.singer_name, this.avatar_url, this.singer_type, this._singer_type_value, this.singer_area, this._singer_area_value, this.singer_lang, this._singer_lang_value, Long.valueOf(this.year_of_birth), this.award, this._award_value, this.letter_of_first_char, super.buildUnknownFields());
        }

        public Builder letter_of_first_char(String r1) {
            this.letter_of_first_char = r1;
            return this;
        }

        public Builder singer_area(SingerArea r2) {
            this.singer_area = r2;
            if (r2 == SingerArea.UNRECOGNIZED) goto L5;
            this._singer_area_value = r2.getValue();
        L5:
            return this;
        }

        public Builder singer_id(Long r3) {
            this.singer_id = r3.longValue();
            return this;
        }

        public Builder singer_lang(Language r2) {
            this.singer_lang = r2;
            if (r2 == Language.UNRECOGNIZED) goto L5;
            this._singer_lang_value = r2.getValue();
        L5:
            return this;
        }

        public Builder singer_name(String r1) {
            this.singer_name = r1;
            return this;
        }

        public Builder singer_type(SingerType r2) {
            this.singer_type = r2;
            if (r2 == SingerType.UNRECOGNIZED) goto L5;
            this._singer_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder year_of_birth(Long r3) {
            this.year_of_birth = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Singer> r0 = ProtoAdapter.newMessageAdapter(Singer.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SINGER_ID = 0L;
        DEFAULT_SINGER_TYPE = SingerType.kSingerTypeMale;
        DEFAULT_SINGER_AREA = SingerArea.kSingerAreaIndonesian;
        DEFAULT_SINGER_LANG = Language.kLangUnknown;
        DEFAULT_YEAR_OF_BIRTH = 0L;
        DEFAULT_AWARD = AwardClass.kAwardClassUnknown;
    }

    public Singer(Long r16, String r17, String r18, SingerType r19, int r20, SingerArea r21, int r22, Language r23, int r24, Long r25, AwardClass r26, int r27, String r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public Singer(Long r2, String r3, String r4, SingerType r5, int r6, SingerArea r7, int r8, Language r9, int r10, Long r11, AwardClass r12, int r13, String r14, ByteString r15) {
        super(ADAPTER, r15);
        this._singer_type_value = DEFAULT_SINGER_TYPE.getValue();
        this._singer_area_value = DEFAULT_SINGER_AREA.getValue();
        this._singer_lang_value = DEFAULT_SINGER_LANG.getValue();
        DEFAULT_AWARD.getValue();
        this.singer_id = r2;
        this.singer_name = r3;
        this.avatar_url = r4;
        this.singer_type = r5;
        this._singer_type_value = r6;
        this.singer_area = r7;
        this._singer_area_value = r8;
        this.singer_lang = r9;
        this._singer_lang_value = r10;
        this.year_of_birth = r11;
        this.award = r12;
        this._award_value = r13;
        this.letter_of_first_char = r14;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Singer) == true) goto L8;
        return false;
    L8:
        Singer r6 = (Singer) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.singer_id, r6.singer_id) == false) goto L37;
        if (Internal.equals(this.singer_name, r6.singer_name) == false) goto L37;
        if (Internal.equals(this.avatar_url, r6.avatar_url) == false) goto L37;
        if (Internal.equals(this.singer_type, r6.singer_type) == false) goto L37;
        if (Internal.equals(Integer.valueOf(this._singer_type_value), Integer.valueOf(r6._singer_type_value)) == false) goto L37;
        if (Internal.equals(this.singer_area, r6.singer_area) == false) goto L37;
        if (Internal.equals(Integer.valueOf(this._singer_area_value), Integer.valueOf(r6._singer_area_value)) == false) goto L37;
        if (Internal.equals(this.singer_lang, r6.singer_lang) == false) goto L37;
        if (Internal.equals(Integer.valueOf(this._singer_lang_value), Integer.valueOf(r6._singer_lang_value)) == false) goto L37;
        if (Internal.equals(this.year_of_birth, r6.year_of_birth) == false) goto L37;
        if (Internal.equals(this.award, r6.award) == false) goto L37;
        if (Internal.equals(Integer.valueOf(this._award_value), Integer.valueOf(r6._award_value)) == false) goto L37;
        if (Internal.equals(this.letter_of_first_char, r6.letter_of_first_char) == false) goto L37;
        return true;
    }

    public final int getAwardValue() {
        return this._award_value;
    }

    public final int getSinger_areaValue() {
        return this._singer_area_value;
    }

    public final int getSinger_langValue() {
        return this._singer_lang_value;
    }

    public final int getSinger_typeValue() {
        return this._singer_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.singer_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.singer_name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.avatar_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        SingerType r12 = this.singer_type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this._singer_type_value) * 37;
        SingerArea r15 = this.singer_area;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this._singer_area_value) * 37;
        Language r18 = this.singer_lang;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this._singer_lang_value) * 37;
        Long r21 = this.year_of_birth;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        AwardClass r24 = this.award;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this._award_value) * 37;
        String r27 = this.letter_of_first_char;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.singer_id = this.singer_id.longValue();
        r0.singer_name = this.singer_name;
        r0.avatar_url = this.avatar_url;
        r0.singer_type = this.singer_type;
        Builder.access$002(r0, this._singer_type_value);
        r0.singer_area = this.singer_area;
        Builder.access$102(r0, this._singer_area_value);
        r0.singer_lang = this.singer_lang;
        Builder.access$202(r0, this._singer_lang_value);
        r0.year_of_birth = this.year_of_birth.longValue();
        r0.award = this.award;
        Builder.access$302(r0, this._award_value);
        r0.letter_of_first_char = this.letter_of_first_char;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
