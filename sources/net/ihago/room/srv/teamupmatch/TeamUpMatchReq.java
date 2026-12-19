package net.ihago.room.srv.teamupmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TeamUpMatchReq extends AndroidMessage<TeamUpMatchReq, Builder> {
    public static final ProtoAdapter<TeamUpMatchReq> ADAPTER = null;
    public static final Parcelable.Creator<TeamUpMatchReq> CREATOR = null;
    public static final String DEFAULT_GID = "";
    public static final Integer DEFAULT_MATCH_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final Map<String, String> gangup_filters;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer match_type;

    public static final class Builder extends Message.Builder<TeamUpMatchReq, Builder> {
        public Map<String, String> gangup_filters;
        public String gid;
        public int match_type;

        public Builder() {
            this.gangup_filters = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TeamUpMatchReq build() {
            return new TeamUpMatchReq(Integer.valueOf(this.match_type), this.gid, this.gangup_filters, super.buildUnknownFields());
        }

        public Builder gangup_filters(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.gangup_filters = r1;
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder match_type(Integer r1) {
            this.match_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TeamUpMatchReq> r0 = ProtoAdapter.newMessageAdapter(TeamUpMatchReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MATCH_TYPE = 0;
    }

    public TeamUpMatchReq(Integer r2, String r3, Map<String, String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public TeamUpMatchReq(Integer r2, String r3, Map<String, String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.match_type = r2;
        this.gid = r3;
        this.gangup_filters = Internal.immutableCopyOf("gangup_filters", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TeamUpMatchReq) == true) goto L8;
        return false;
    L8:
        TeamUpMatchReq r6 = (TeamUpMatchReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.match_type, r6.match_type) == false) goto L17;
        if (Internal.equals(this.gid, r6.gid) == false) goto L17;
        if (this.gangup_filters.equals(r6.gangup_filters) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.match_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.gid;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.gangup_filters.hashCode();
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
        r0.match_type = this.match_type.intValue();
        r0.gid = this.gid;
        r0.gangup_filters = Internal.copyOf(this.gangup_filters);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
