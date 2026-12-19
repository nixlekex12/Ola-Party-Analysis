package net.ihago.ymicro.api.hmmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Notify extends AndroidMessage<Notify, Builder> {
    public static final ProtoAdapter<Notify> ADAPTER = null;
    public static final Parcelable.Creator<Notify> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.api.hmmatch.BuyGiftNotify#ADAPTER", tag = 10)
    public final BuyGiftNotify buy_gift_notify;

    @WireField(adapter = "net.ihago.ymicro.api.hmmatch.BuyMatchCountNotify#ADAPTER", tag = 11)
    public final BuyMatchCountNotify buy_match_count_notify;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 3)
    public final List<Integer> uris;

    public static final class Builder extends Message.Builder<Notify, Builder> {
        public BuyGiftNotify buy_gift_notify;
        public BuyMatchCountNotify buy_match_count_notify;
        public Header header;
        public int uri;
        public List<Integer> uris;

        public Builder() {
            this.uris = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Notify build() {
            return new Notify(this.header, Integer.valueOf(this.uri), this.uris, this.buy_gift_notify, this.buy_match_count_notify, super.buildUnknownFields());
        }

        public Builder buy_gift_notify(BuyGiftNotify r1) {
            this.buy_gift_notify = r1;
            return this;
        }

        public Builder buy_match_count_notify(BuyMatchCountNotify r1) {
            this.buy_match_count_notify = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }

        public Builder uris(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.uris = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Notify> r0 = ProtoAdapter.newMessageAdapter(Notify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public Notify(Header r8, Integer r9, List<Integer> r10, BuyGiftNotify r11, BuyMatchCountNotify r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public Notify(Header r2, Integer r3, List<Integer> r4, BuyGiftNotify r5, BuyMatchCountNotify r6, ByteString r7) {
        super(ADAPTER, r7);
        this.header = r2;
        this.uri = r3;
        this.uris = Internal.immutableCopyOf("uris", r4);
        this.buy_gift_notify = r5;
        this.buy_match_count_notify = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Notify) == true) goto L8;
        return false;
    L8:
        Notify r6 = (Notify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L21;
        if (Internal.equals(this.uri, r6.uri) == false) goto L21;
        if (this.uris.equals(r6.uris) == false) goto L21;
        if (Internal.equals(this.buy_gift_notify, r6.buy_gift_notify) == false) goto L21;
        if (Internal.equals(this.buy_match_count_notify, r6.buy_match_count_notify) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.uris.hashCode()) * 37;
        BuyGiftNotify r9 = this.buy_gift_notify;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        BuyMatchCountNotify r12 = this.buy_match_count_notify;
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
        r0.header = this.header;
        r0.uri = this.uri.intValue();
        r0.uris = Internal.copyOf(this.uris);
        r0.buy_gift_notify = this.buy_gift_notify;
        r0.buy_match_count_notify = this.buy_match_count_notify;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
