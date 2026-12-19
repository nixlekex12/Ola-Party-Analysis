package net.ihago.money.api.giftpanel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiftBoxDesc extends AndroidMessage<GiftBoxDesc, Builder> {
    public static final ProtoAdapter<GiftBoxDesc> ADAPTER = null;
    public static final Parcelable.Creator<GiftBoxDesc> CREATOR = null;
    public static final String DEFAULT_BG_PIC = "";
    public static final String DEFAULT_TEXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String bg_pic;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<Reward> gifts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String text;

    public static final class Builder extends Message.Builder<GiftBoxDesc, Builder> {
        public String bg_pic;
        public List<Reward> gifts;
        public String text;

        public Builder() {
            this.gifts = Internal.newMutableList();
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
        public GiftBoxDesc build() {
            return new GiftBoxDesc(this.text, this.bg_pic, this.gifts, super.buildUnknownFields());
        }

        public Builder gifts(List<Reward> r1) {
            Internal.checkElementsNotNull(r1);
            this.gifts = r1;
            return this;
        }

        public Builder text(String r1) {
            this.text = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GiftBoxDesc> r0 = ProtoAdapter.newMessageAdapter(GiftBoxDesc.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GiftBoxDesc(String r2, String r3, List<Reward> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GiftBoxDesc(String r2, String r3, List<Reward> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.text = r2;
        this.bg_pic = r3;
        this.gifts = Internal.immutableCopyOf("gifts", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftBoxDesc) == true) goto L8;
        return false;
    L8:
        GiftBoxDesc r6 = (GiftBoxDesc) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.text, r6.text) == false) goto L17;
        if (Internal.equals(this.bg_pic, r6.bg_pic) == false) goto L17;
        if (this.gifts.equals(r6.gifts) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.text;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.bg_pic;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.gifts.hashCode();
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.text = this.text;
        r0.bg_pic = this.bg_pic;
        r0.gifts = Internal.copyOf(this.gifts);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
