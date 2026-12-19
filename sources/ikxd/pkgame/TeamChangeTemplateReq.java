package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TeamChangeTemplateReq extends AndroidMessage<TeamChangeTemplateReq, Builder> {
    public static final ProtoAdapter<TeamChangeTemplateReq> ADAPTER = null;
    public static final Parcelable.Creator<TeamChangeTemplateReq> CREATOR = null;
    public static final Integer DEFAULT_TARGET_TEMPLATE = null;
    public static final String DEFAULT_TEAM_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer target_template;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String team_id;

    public static final class Builder extends Message.Builder<TeamChangeTemplateReq, Builder> {
        public int target_template;
        public String team_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TeamChangeTemplateReq build() {
            return new TeamChangeTemplateReq(this.team_id, Integer.valueOf(this.target_template), super.buildUnknownFields());
        }

        public Builder target_template(Integer r1) {
            this.target_template = r1.intValue();
            return this;
        }

        public Builder team_id(String r1) {
            this.team_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TeamChangeTemplateReq> r0 = ProtoAdapter.newMessageAdapter(TeamChangeTemplateReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TARGET_TEMPLATE = 0;
    }

    public TeamChangeTemplateReq(String r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public TeamChangeTemplateReq(String r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.team_id = r2;
        this.target_template = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TeamChangeTemplateReq) == true) goto L8;
        return false;
    L8:
        TeamChangeTemplateReq r6 = (TeamChangeTemplateReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.team_id, r6.team_id) == false) goto L15;
        if (Internal.equals(this.target_template, r6.target_template) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.team_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.target_template;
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
        r0.team_id = this.team_id;
        r0.target_template = this.target_template.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
