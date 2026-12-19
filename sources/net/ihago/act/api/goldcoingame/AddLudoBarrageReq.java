package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class AddLudoBarrageReq extends AndroidMessage<AddLudoBarrageReq, Builder> {
    public static final ProtoAdapter<AddLudoBarrageReq> ADAPTER = null;
    public static final Parcelable.Creator<AddLudoBarrageReq> CREATOR = null;
    public static final String DEFAULT_SIGN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.LudoBarrage#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<LudoBarrage> barrage;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String sign;

    public static final class Builder extends Message.Builder<AddLudoBarrageReq, Builder> {
        public List<LudoBarrage> barrage;
        public String sign;

        public Builder() {
            this.barrage = Internal.newMutableList();
        }

        public Builder barrage(List<LudoBarrage> r1) {
            Internal.checkElementsNotNull(r1);
            this.barrage = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AddLudoBarrageReq build() {
            return new AddLudoBarrageReq(this.sign, this.barrage, super.buildUnknownFields());
        }

        public Builder sign(String r1) {
            this.sign = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AddLudoBarrageReq> r0 = ProtoAdapter.newMessageAdapter(AddLudoBarrageReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AddLudoBarrageReq(String r2, List<LudoBarrage> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public AddLudoBarrageReq(String r2, List<LudoBarrage> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.sign = r2;
        this.barrage = Internal.immutableCopyOf("barrage", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddLudoBarrageReq) == true) goto L8;
        return false;
    L8:
        AddLudoBarrageReq r6 = (AddLudoBarrageReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.sign, r6.sign) == false) goto L15;
        if (this.barrage.equals(r6.barrage) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.sign;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.barrage.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sign = this.sign;
        r0.barrage = Internal.copyOf(this.barrage);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
