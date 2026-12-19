package biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityEntry extends AndroidMessage<ActivityEntry, Builder> {
    public static final ProtoAdapter<ActivityEntry> ADAPTER = null;
    public static final Parcelable.Creator<ActivityEntry> CREATOR = null;
    public static final String DEFAULT_AB_KEY = "";
    public static final String DEFAULT_COMPAT_PNG = "";
    public static final Boolean DEFAULT_IS_OPEN = null;
    public static final String DEFAULT_JUMP = "";
    public static final Integer DEFAULT_RES_TYPE = null;
    public static final String DEFAULT_RES_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String ab_key;

    @WireField(adapter = "biz.VerRange#ADAPTER", tag = 10)
    public final VerRange and;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String compat_png;

    @WireField(adapter = "biz.VerRange#ADAPTER", tag = 11)
    public final VerRange ios;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 15)
    public final Boolean is_open;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String jump;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer res_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String res_url;

    @WireField(adapter = "biz.TimeRange#ADAPTER", tag = 14)
    public final TimeRange valid_time;

    public static final class Builder extends Message.Builder<ActivityEntry, Builder> {
        public String ab_key;
        public VerRange and;
        public String compat_png;
        public VerRange ios;
        public boolean is_open;
        public String jump;
        public int res_type;
        public String res_url;
        public TimeRange valid_time;

        public Builder() {
        }

        public Builder ab_key(String r1) {
            this.ab_key = r1;
            return this;
        }

        public Builder and(VerRange r1) {
            this.and = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ActivityEntry build() {
            return new ActivityEntry(Integer.valueOf(this.res_type), this.res_url, this.jump, this.and, this.ios, this.compat_png, this.ab_key, this.valid_time, Boolean.valueOf(this.is_open), super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder compat_png(String r1) {
            this.compat_png = r1;
            return this;
        }

        public Builder ios(VerRange r1) {
            this.ios = r1;
            return this;
        }

        public Builder is_open(Boolean r1) {
            this.is_open = r1.booleanValue();
            return this;
        }

        public Builder jump(String r1) {
            this.jump = r1;
            return this;
        }

        public Builder res_type(Integer r1) {
            this.res_type = r1.intValue();
            return this;
        }

        public Builder res_url(String r1) {
            this.res_url = r1;
            return this;
        }

        public Builder valid_time(TimeRange r1) {
            this.valid_time = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ActivityEntry> r0 = ProtoAdapter.newMessageAdapter(ActivityEntry.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RES_TYPE = 0;
        DEFAULT_IS_OPEN = Boolean.FALSE;
    }

    public ActivityEntry(Integer r12, String r13, String r14, VerRange r15, VerRange r16, String r17, String r18, TimeRange r19, Boolean r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public ActivityEntry(Integer r2, String r3, String r4, VerRange r5, VerRange r6, String r7, String r8, TimeRange r9, Boolean r10, ByteString r11) {
        super(ADAPTER, r11);
        this.res_type = r2;
        this.res_url = r3;
        this.jump = r4;
        this.and = r5;
        this.ios = r6;
        this.compat_png = r7;
        this.ab_key = r8;
        this.valid_time = r9;
        this.is_open = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ActivityEntry) == true) goto L8;
        return false;
    L8:
        ActivityEntry r6 = (ActivityEntry) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.res_type, r6.res_type) == false) goto L29;
        if (Internal.equals(this.res_url, r6.res_url) == false) goto L29;
        if (Internal.equals(this.jump, r6.jump) == false) goto L29;
        if (Internal.equals(this.and, r6.and) == false) goto L29;
        if (Internal.equals(this.ios, r6.ios) == false) goto L29;
        if (Internal.equals(this.compat_png, r6.compat_png) == false) goto L29;
        if (Internal.equals(this.ab_key, r6.ab_key) == false) goto L29;
        if (Internal.equals(this.valid_time, r6.valid_time) == false) goto L29;
        if (Internal.equals(this.is_open, r6.is_open) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.res_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.res_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.jump;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        VerRange r12 = this.and;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        VerRange r15 = this.ios;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.compat_png;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.ab_key;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        TimeRange r24 = this.valid_time;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.is_open;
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
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.res_type = this.res_type.intValue();
        r0.res_url = this.res_url;
        r0.jump = this.jump;
        r0.and = this.and;
        r0.ios = this.ios;
        r0.compat_png = this.compat_png;
        r0.ab_key = this.ab_key;
        r0.valid_time = this.valid_time;
        r0.is_open = this.is_open.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
