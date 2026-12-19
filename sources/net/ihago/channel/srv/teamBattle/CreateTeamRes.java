package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CreateTeamRes extends AndroidMessage<CreateTeamRes, Builder> {
    public static final ProtoAdapter<CreateTeamRes> ADAPTER = null;
    public static final Parcelable.Creator<CreateTeamRes> CREATOR = null;
    public static final Integer DEFAULT_TABLENUM = null;
    public static final String DEFAULT_TEAMID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer tableNum;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String teamID;

    public static final class Builder extends Message.Builder<CreateTeamRes, Builder> {
        public Result result;
        public int tableNum;
        public String teamID;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CreateTeamRes build() {
            return new CreateTeamRes(this.result, Integer.valueOf(this.tableNum), this.teamID, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tableNum(Integer r1) {
            this.tableNum = r1.intValue();
            return this;
        }

        public Builder teamID(String r1) {
            this.teamID = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CreateTeamRes> r0 = ProtoAdapter.newMessageAdapter(CreateTeamRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TABLENUM = 0;
    }

    public CreateTeamRes(Result r2, Integer r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public CreateTeamRes(Result r2, Integer r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.tableNum = r3;
        this.teamID = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CreateTeamRes) == true) goto L8;
        return false;
    L8:
        CreateTeamRes r6 = (CreateTeamRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.tableNum, r6.tableNum) == false) goto L17;
        if (Internal.equals(this.teamID, r6.teamID) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.tableNum;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.teamID;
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
        r0.result = this.result;
        r0.tableNum = this.tableNum.intValue();
        r0.teamID = this.teamID;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
