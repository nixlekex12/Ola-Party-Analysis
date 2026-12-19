package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TeamMatchRes extends AndroidMessage<TeamMatchRes, Builder> {
    public static final ProtoAdapter<TeamMatchRes> ADAPTER = null;
    public static final Parcelable.Creator<TeamMatchRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_GOLD = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean is_gold;

    public static final class Builder extends Message.Builder<TeamMatchRes, Builder> {
        public boolean is_gold;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TeamMatchRes build() {
            return new TeamMatchRes(Boolean.valueOf(this.is_gold), super.buildUnknownFields());
        }

        public Builder is_gold(Boolean r1) {
            this.is_gold = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TeamMatchRes> r0 = ProtoAdapter.newMessageAdapter(TeamMatchRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_GOLD = Boolean.FALSE;
    }

    public TeamMatchRes(Boolean r2) {
        this(r2, ByteString.EMPTY);
    }

    public TeamMatchRes(Boolean r2, ByteString r3) {
        super(ADAPTER, r3);
        this.is_gold = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TeamMatchRes) == true) goto L8;
        return false;
    L8:
        TeamMatchRes r6 = (TeamMatchRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.is_gold, r6.is_gold) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.is_gold;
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
        r0.is_gold = this.is_gold.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
