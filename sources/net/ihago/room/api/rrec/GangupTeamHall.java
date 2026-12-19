package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GangupTeamHall extends AndroidMessage<GangupTeamHall, Builder> {
    public static final ProtoAdapter<GangupTeamHall> ADAPTER = null;
    public static final Parcelable.Creator<GangupTeamHall> CREATOR = null;
    public static final String DEFAULT_CONTENT = "";
    public static final String DEFAULT_COVER = "";
    public static final String DEFAULT_GAME_ID = "";
    public static final Integer DEFAULT_POSITION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cover;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer position;

    public static final class Builder extends Message.Builder<GangupTeamHall, Builder> {
        public String content;
        public String cover;
        public String game_id;
        public int position;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GangupTeamHall build() {
            return new GangupTeamHall(this.cover, this.game_id, Integer.valueOf(this.position), this.content, super.buildUnknownFields());
        }

        public Builder content(String r1) {
            this.content = r1;
            return this;
        }

        public Builder cover(String r1) {
            this.cover = r1;
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder position(Integer r1) {
            this.position = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GangupTeamHall> r0 = ProtoAdapter.newMessageAdapter(GangupTeamHall.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_POSITION = 0;
    }

    public GangupTeamHall(String r7, String r8, Integer r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GangupTeamHall(String r2, String r3, Integer r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.cover = r2;
        this.game_id = r3;
        this.position = r4;
        this.content = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GangupTeamHall) == true) goto L8;
        return false;
    L8:
        GangupTeamHall r6 = (GangupTeamHall) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.cover, r6.cover) == false) goto L19;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L19;
        if (Internal.equals(this.position, r6.position) == false) goto L19;
        if (Internal.equals(this.content, r6.content) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cover;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.game_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.position;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.content;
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
        r0.cover = this.cover;
        r0.game_id = this.game_id;
        r0.position = this.position.intValue();
        r0.content = this.content;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
