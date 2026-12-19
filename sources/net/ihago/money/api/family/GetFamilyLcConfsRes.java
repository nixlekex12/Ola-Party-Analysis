package net.ihago.money.api.family;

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
public final class GetFamilyLcConfsRes extends AndroidMessage<GetFamilyLcConfsRes, Builder> {
    public static final ProtoAdapter<GetFamilyLcConfsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetFamilyLcConfsRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.family.FamilyLvConf#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<FamilyLvConf> confs;

    @WireField(adapter = "net.ihago.money.api.family.MemberLvConf#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<MemberLvConf> member_confs;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.family.ScoreSource#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<ScoreSource> score_sources;

    public static final class Builder extends Message.Builder<GetFamilyLcConfsRes, Builder> {
        public List<FamilyLvConf> confs;
        public List<MemberLvConf> member_confs;
        public Result result;
        public List<ScoreSource> score_sources;

        public Builder() {
            this.confs = Internal.newMutableList();
            this.score_sources = Internal.newMutableList();
            this.member_confs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFamilyLcConfsRes build() {
            return new GetFamilyLcConfsRes(this.result, this.confs, this.score_sources, this.member_confs, super.buildUnknownFields());
        }

        public Builder confs(List<FamilyLvConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.confs = r1;
            return this;
        }

        public Builder member_confs(List<MemberLvConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.member_confs = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder score_sources(List<ScoreSource> r1) {
            Internal.checkElementsNotNull(r1);
            this.score_sources = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetFamilyLcConfsRes> r0 = ProtoAdapter.newMessageAdapter(GetFamilyLcConfsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetFamilyLcConfsRes(Result r7, List<FamilyLvConf> r8, List<ScoreSource> r9, List<MemberLvConf> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetFamilyLcConfsRes(Result r2, List<FamilyLvConf> r3, List<ScoreSource> r4, List<MemberLvConf> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.confs = Internal.immutableCopyOf("confs", r3);
        this.score_sources = Internal.immutableCopyOf("score_sources", r4);
        this.member_confs = Internal.immutableCopyOf("member_confs", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFamilyLcConfsRes) == true) goto L8;
        return false;
    L8:
        GetFamilyLcConfsRes r6 = (GetFamilyLcConfsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.confs.equals(r6.confs) == false) goto L19;
        if (this.score_sources.equals(r6.score_sources) == false) goto L19;
        if (this.member_confs.equals(r6.member_confs) == false) goto L19;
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
        int r4 = ((((((r1 + r3) * 37) + this.confs.hashCode()) * 37) + this.score_sources.hashCode()) * 37) + this.member_confs.hashCode();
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
        r0.confs = Internal.copyOf(this.confs);
        r0.score_sources = Internal.copyOf(this.score_sources);
        r0.member_confs = Internal.copyOf(this.member_confs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
