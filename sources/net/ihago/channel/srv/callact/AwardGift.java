package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AwardGift extends AndroidMessage<AwardGift, Builder> {
    public static final ProtoAdapter<AwardGift> ADAPTER = null;
    public static final Parcelable.Creator<AwardGift> CREATOR = null;
    public static final Long DEFAULT_DIAMOND = null;
    public static final String DEFAULT_ICON = "";
    public static final Long DEFAULT_ID = null;
    public static final String DEFAULT_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long diamond;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    public static final class Builder extends Message.Builder<AwardGift, Builder> {
        public long diamond;
        public String icon;
        public long id;
        public String name;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AwardGift build() {
            return new AwardGift(Long.valueOf(this.id), this.name, Long.valueOf(this.diamond), this.icon, super.buildUnknownFields());
        }

        public Builder diamond(Long r3) {
            this.diamond = r3.longValue();
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AwardGift> r0 = ProtoAdapter.newMessageAdapter(AwardGift.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_DIAMOND = 0L;
    }

    public AwardGift(Long r7, String r8, Long r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public AwardGift(Long r2, String r3, Long r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.id = r2;
        this.name = r3;
        this.diamond = r4;
        this.icon = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AwardGift) == true) goto L8;
        return false;
    L8:
        AwardGift r6 = (AwardGift) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L19;
        if (Internal.equals(this.name, r6.name) == false) goto L19;
        if (Internal.equals(this.diamond, r6.diamond) == false) goto L19;
        if (Internal.equals(this.icon, r6.icon) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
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
        Long r9 = this.diamond;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.icon;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id.longValue();
        r0.name = this.name;
        r0.diamond = this.diamond.longValue();
        r0.icon = this.icon;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
