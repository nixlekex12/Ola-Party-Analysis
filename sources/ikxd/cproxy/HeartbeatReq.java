package ikxd.cproxy;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class HeartbeatReq extends AndroidMessage<HeartbeatReq, Builder> {
    public static final ProtoAdapter<HeartbeatReq> ADAPTER = null;
    public static final Parcelable.Creator<HeartbeatReq> CREATOR = null;
    public static final Boolean DEFAULT_BACK_GROUND = null;
    public static final Boolean DEFAULT_CHANGED = null;
    public static final String DEFAULT_GAME_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean back_ground;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean changed;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String game_id;

    public static final class Builder extends Message.Builder<HeartbeatReq, Builder> {
        public boolean back_ground;
        public boolean changed;
        public String game_id;

        public Builder() {
        }

        public Builder back_ground(Boolean r1) {
            this.back_ground = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public HeartbeatReq build() {
            return new HeartbeatReq(this.game_id, Boolean.valueOf(this.changed), Boolean.valueOf(this.back_ground), super.buildUnknownFields());
        }

        public Builder changed(Boolean r1) {
            this.changed = r1.booleanValue();
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<HeartbeatReq> r0 = ProtoAdapter.newMessageAdapter(HeartbeatReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_CHANGED = r1;
        DEFAULT_BACK_GROUND = r1;
    }

    public HeartbeatReq(String r2, Boolean r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public HeartbeatReq(String r2, Boolean r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.game_id = r2;
        this.changed = r3;
        this.back_ground = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof HeartbeatReq) == true) goto L8;
        return false;
    L8:
        HeartbeatReq r6 = (HeartbeatReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L17;
        if (Internal.equals(this.changed, r6.changed) == false) goto L17;
        if (Internal.equals(this.back_ground, r6.back_ground) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.game_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.changed;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.back_ground;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.game_id = this.game_id;
        r0.changed = this.changed.booleanValue();
        r0.back_ground = this.back_ground.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
