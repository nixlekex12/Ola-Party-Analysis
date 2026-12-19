package net.ihago.channel.srv.roompk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class StartNotify extends AndroidMessage<StartNotify, Builder> {
    public static final ProtoAdapter<StartNotify> ADAPTER = null;
    public static final Parcelable.Creator<StartNotify> CREATOR = null;
    public static final String DEFAULT_PK_ID = "";
    public static final Long DEFAULT_SECONDS = null;
    public static final Long DEFAULT_STATE_PK_FINISH_TIMESTAMP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String pk_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long state_pk_finish_timestamp;

    @WireField(adapter = "net.ihago.channel.srv.roompk.Teams#ADAPTER", tag = 2)
    public final Teams teams;

    public static final class Builder extends Message.Builder<StartNotify, Builder> {
        public String pk_id;
        public long seconds;
        public long state_pk_finish_timestamp;
        public Teams teams;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public StartNotify build() {
            return new StartNotify(this.pk_id, this.teams, Long.valueOf(this.seconds), Long.valueOf(this.state_pk_finish_timestamp), super.buildUnknownFields());
        }

        public Builder pk_id(String r1) {
            this.pk_id = r1;
            return this;
        }

        public Builder seconds(Long r3) {
            this.seconds = r3.longValue();
            return this;
        }

        public Builder state_pk_finish_timestamp(Long r3) {
            this.state_pk_finish_timestamp = r3.longValue();
            return this;
        }

        public Builder teams(Teams r1) {
            this.teams = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<StartNotify> r0 = ProtoAdapter.newMessageAdapter(StartNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SECONDS = 0L;
        DEFAULT_STATE_PK_FINISH_TIMESTAMP = 0L;
    }

    public StartNotify(String r7, Teams r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public StartNotify(String r2, Teams r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.pk_id = r2;
        this.teams = r3;
        this.seconds = r4;
        this.state_pk_finish_timestamp = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StartNotify) == true) goto L8;
        return false;
    L8:
        StartNotify r6 = (StartNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.pk_id, r6.pk_id) == false) goto L19;
        if (Internal.equals(this.teams, r6.teams) == false) goto L19;
        if (Internal.equals(this.seconds, r6.seconds) == false) goto L19;
        if (Internal.equals(this.state_pk_finish_timestamp, r6.state_pk_finish_timestamp) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.pk_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Teams r6 = this.teams;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.seconds;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.state_pk_finish_timestamp;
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
        r0.pk_id = this.pk_id;
        r0.teams = this.teams;
        r0.seconds = this.seconds.longValue();
        r0.state_pk_finish_timestamp = this.state_pk_finish_timestamp.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
