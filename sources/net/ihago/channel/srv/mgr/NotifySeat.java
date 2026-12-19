package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.SeatUser;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifySeat extends AndroidMessage<NotifySeat, Builder> {
    public static final ProtoAdapter<NotifySeat> ADAPTER = null;
    public static final Parcelable.Creator<NotifySeat> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.SeatUser#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<SeatUser> seat_users;

    public static final class Builder extends Message.Builder<NotifySeat, Builder> {
        public List<SeatUser> seat_users;

        public Builder() {
            this.seat_users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifySeat build() {
            return new NotifySeat(this.seat_users, super.buildUnknownFields());
        }

        public Builder seat_users(List<SeatUser> r1) {
            Internal.checkElementsNotNull(r1);
            this.seat_users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NotifySeat> r0 = ProtoAdapter.newMessageAdapter(NotifySeat.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public NotifySeat(List<SeatUser> r2) {
        this(r2, ByteString.EMPTY);
    }

    public NotifySeat(List<SeatUser> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.seat_users = Internal.immutableCopyOf("seat_users", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifySeat) == true) goto L8;
        return false;
    L8:
        NotifySeat r6 = (NotifySeat) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.seat_users.equals(r6.seat_users) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.seat_users.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.seat_users = Internal.copyOf(this.seat_users);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
