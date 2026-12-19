package net.ihago.money.api.fans_club;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FansClubJoin extends AndroidMessage<FansClubJoin, Builder> {
    public static final ProtoAdapter<FansClubJoin> ADAPTER = null;
    public static final Parcelable.Creator<FansClubJoin> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.fans_club.Club#ADAPTER", tag = 1)
    public final Club club;

    public static final class Builder extends Message.Builder<FansClubJoin, Builder> {
        public Club club;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FansClubJoin build() {
            return new FansClubJoin(this.club, super.buildUnknownFields());
        }

        public Builder club(Club r1) {
            this.club = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FansClubJoin> r0 = ProtoAdapter.newMessageAdapter(FansClubJoin.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public FansClubJoin(Club r2) {
        this(r2, ByteString.EMPTY);
    }

    public FansClubJoin(Club r2, ByteString r3) {
        super(ADAPTER, r3);
        this.club = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FansClubJoin) == true) goto L8;
        return false;
    L8:
        FansClubJoin r6 = (FansClubJoin) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.club, r6.club) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Club r2 = this.club;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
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
        r0.club = this.club;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
