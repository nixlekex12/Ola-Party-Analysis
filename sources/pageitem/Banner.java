package pageitem;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes12.dex */
public final class Banner extends AndroidMessage<Banner, Builder> {
    public static final ProtoAdapter<Banner> ADAPTER = null;
    public static final Parcelable.Creator<Banner> CREATOR = null;
    public static final Long DEFAULT_BEGIN = null;
    public static final String DEFAULT_BID = "";
    public static final Long DEFAULT_END = null;
    public static final String DEFAULT_IMAGE = "";
    public static final String DEFAULT_JUMP = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long begin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String bid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String jump;

    public static final class Builder extends Message.Builder<Banner, Builder> {
        public long begin;
        public String bid;
        public long end;
        public String image;
        public String jump;

        public Builder() {
        }

        public Builder begin(Long r3) {
            this.begin = r3.longValue();
            return this;
        }

        public Builder bid(String r1) {
            this.bid = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Banner build() {
            return new Banner(this.image, this.jump, Long.valueOf(this.begin), Long.valueOf(this.end), this.bid, super.buildUnknownFields());
        }

        public Builder end(Long r3) {
            this.end = r3.longValue();
            return this;
        }

        public Builder image(String r1) {
            this.image = r1;
            return this;
        }

        public Builder jump(String r1) {
            this.jump = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Banner> r0 = ProtoAdapter.newMessageAdapter(Banner.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BEGIN = 0L;
        DEFAULT_END = 0L;
    }

    public Banner(String r8, String r9, Long r10, Long r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public Banner(String r2, String r3, Long r4, Long r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.image = r2;
        this.jump = r3;
        this.begin = r4;
        this.end = r5;
        this.bid = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Banner) == true) goto L8;
        return false;
    L8:
        Banner r6 = (Banner) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.image, r6.image) == false) goto L21;
        if (Internal.equals(this.jump, r6.jump) == false) goto L21;
        if (Internal.equals(this.begin, r6.begin) == false) goto L21;
        if (Internal.equals(this.end, r6.end) == false) goto L21;
        if (Internal.equals(this.bid, r6.bid) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.image;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.jump;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.begin;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.end;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.bid;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.image = this.image;
        r0.jump = this.jump;
        r0.begin = this.begin.longValue();
        r0.end = this.end.longValue();
        r0.bid = this.bid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
