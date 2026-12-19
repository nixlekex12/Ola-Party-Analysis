package net.ihago.money.api.giftpanel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiftSvgDescV2 extends AndroidMessage<GiftSvgDescV2, Builder> {
    public static final ProtoAdapter<GiftSvgDescV2> ADAPTER = null;
    public static final Parcelable.Creator<GiftSvgDescV2> CREATOR = null;
    public static final String DEFAULT_BG_PIC = "";
    public static final String DEFAULT_LEFT_PIC = "";
    public static final String DEFAULT_MIDDLE_TEXT = "";
    public static final Long DEFAULT_PROGRESS = null;
    public static final Long DEFAULT_TARGET = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String bg_pic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String left_pic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String middle_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long progress;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long target;

    public static final class Builder extends Message.Builder<GiftSvgDescV2, Builder> {
        public String bg_pic;
        public String left_pic;
        public String middle_text;
        public long progress;
        public long target;

        public Builder() {
        }

        public Builder bg_pic(String r1) {
            this.bg_pic = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiftSvgDescV2 build() {
            return new GiftSvgDescV2(this.left_pic, this.middle_text, Long.valueOf(this.progress), Long.valueOf(this.target), this.bg_pic, super.buildUnknownFields());
        }

        public Builder left_pic(String r1) {
            this.left_pic = r1;
            return this;
        }

        public Builder middle_text(String r1) {
            this.middle_text = r1;
            return this;
        }

        public Builder progress(Long r3) {
            this.progress = r3.longValue();
            return this;
        }

        public Builder target(Long r3) {
            this.target = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GiftSvgDescV2> r0 = ProtoAdapter.newMessageAdapter(GiftSvgDescV2.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PROGRESS = 0L;
        DEFAULT_TARGET = 0L;
    }

    public GiftSvgDescV2(String r8, String r9, Long r10, Long r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GiftSvgDescV2(String r2, String r3, Long r4, Long r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.left_pic = r2;
        this.middle_text = r3;
        this.progress = r4;
        this.target = r5;
        this.bg_pic = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftSvgDescV2) == true) goto L8;
        return false;
    L8:
        GiftSvgDescV2 r6 = (GiftSvgDescV2) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.left_pic, r6.left_pic) == false) goto L21;
        if (Internal.equals(this.middle_text, r6.middle_text) == false) goto L21;
        if (Internal.equals(this.progress, r6.progress) == false) goto L21;
        if (Internal.equals(this.target, r6.target) == false) goto L21;
        if (Internal.equals(this.bg_pic, r6.bg_pic) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.left_pic;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.middle_text;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.progress;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.target;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.bg_pic;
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
        r0.left_pic = this.left_pic;
        r0.middle_text = this.middle_text;
        r0.progress = this.progress.longValue();
        r0.target = this.target.longValue();
        r0.bg_pic = this.bg_pic;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
