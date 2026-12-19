package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class LeaveTeamRes extends AndroidMessage<LeaveTeamRes, Builder> {
    public static final ProtoAdapter<LeaveTeamRes> ADAPTER = null;
    public static final Parcelable.Creator<LeaveTeamRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<LeaveTeamRes, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LeaveTeamRes build() {
            return new LeaveTeamRes(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<LeaveTeamRes> r0 = ProtoAdapter.newMessageAdapter(LeaveTeamRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public LeaveTeamRes() {
        this(ByteString.EMPTY);
    }

    public LeaveTeamRes(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof LeaveTeamRes) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((LeaveTeamRes) r2).unknownFields());
    }

    public int hashCode() {
        return unknownFields().hashCode();
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
