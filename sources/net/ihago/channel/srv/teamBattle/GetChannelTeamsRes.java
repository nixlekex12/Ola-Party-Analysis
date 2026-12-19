package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetChannelTeamsRes extends AndroidMessage<GetChannelTeamsRes, Builder> {
    public static final ProtoAdapter<GetChannelTeamsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetChannelTeamsRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.ChallengeInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<ChallengeInfo> clgInfos;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.TeamInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<TeamInfo> teamInfos;

    public static final class Builder extends Message.Builder<GetChannelTeamsRes, Builder> {
        public List<ChallengeInfo> clgInfos;
        public Result result;
        public List<TeamInfo> teamInfos;

        public Builder() {
            this.teamInfos = Internal.newMutableList();
            this.clgInfos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetChannelTeamsRes build() {
            return new GetChannelTeamsRes(this.result, this.teamInfos, this.clgInfos, super.buildUnknownFields());
        }

        public Builder clgInfos(List<ChallengeInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.clgInfos = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder teamInfos(List<TeamInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.teamInfos = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetChannelTeamsRes> r0 = ProtoAdapter.newMessageAdapter(GetChannelTeamsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetChannelTeamsRes(Result r2, List<TeamInfo> r3, List<ChallengeInfo> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetChannelTeamsRes(Result r2, List<TeamInfo> r3, List<ChallengeInfo> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.teamInfos = Internal.immutableCopyOf("teamInfos", r3);
        this.clgInfos = Internal.immutableCopyOf("clgInfos", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetChannelTeamsRes) == true) goto L8;
        return false;
    L8:
        GetChannelTeamsRes r6 = (GetChannelTeamsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.teamInfos.equals(r6.teamInfos) == false) goto L17;
        if (this.clgInfos.equals(r6.clgInfos) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.teamInfos.hashCode()) * 37) + this.clgInfos.hashCode();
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
        r0.result = this.result;
        r0.teamInfos = Internal.copyOf(this.teamInfos);
        r0.clgInfos = Internal.copyOf(this.clgInfos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
