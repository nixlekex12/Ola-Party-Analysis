package net.ihago.channel.srv.innerpk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Teams extends AndroidMessage<Teams, Builder> {
    public static final ProtoAdapter<Teams> ADAPTER = null;
    public static final Parcelable.Creator<Teams> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.innerpk.Team#ADAPTER", tag = 1)
    public final Team left;

    @WireField(adapter = "net.ihago.channel.srv.innerpk.Team#ADAPTER", tag = 2)
    public final Team right;

    public static final class Builder extends Message.Builder<Teams, Builder> {
        public Team left;
        public Team right;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Teams build() {
            return new Teams(this.left, this.right, super.buildUnknownFields());
        }

        public Builder left(Team r1) {
            this.left = r1;
            return this;
        }

        public Builder right(Team r1) {
            this.right = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Teams> r0 = ProtoAdapter.newMessageAdapter(Teams.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public Teams(Team r2, Team r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public Teams(Team r2, Team r3, ByteString r4) {
        super(ADAPTER, r4);
        this.left = r2;
        this.right = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Teams) == true) goto L8;
        return false;
    L8:
        Teams r6 = (Teams) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.left, r6.left) == false) goto L15;
        if (Internal.equals(this.right, r6.right) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Team r2 = this.left;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Team r6 = this.right;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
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
        r0.left = this.left;
        r0.right = this.right;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
