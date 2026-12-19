package net.ihago.recommend.api.discovery;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import net.ihago.channel.srv.callact.ActDetail;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFirstPageMastersRes extends AndroidMessage<GetFirstPageMastersRes, Builder> {
    public static final ProtoAdapter<GetFirstPageMastersRes> ADAPTER = null;
    public static final Parcelable.Creator<GetFirstPageMastersRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.callact.ActDetail#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<ActDetail> act_masters;

    @WireField(adapter = "net.ihago.recommend.api.discovery.GameMaster#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<GameMaster> game_masters;

    @WireField(adapter = "net.ihago.recommend.api.discovery.KtvMaster#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<KtvMaster> ktv_masters;

    @WireField(adapter = "net.ihago.recommend.api.discovery.PartyMaster#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<PartyMaster> party_masters;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetFirstPageMastersRes, Builder> {
        public List<ActDetail> act_masters;
        public List<GameMaster> game_masters;
        public List<KtvMaster> ktv_masters;
        public List<PartyMaster> party_masters;
        public Result result;

        public Builder() {
            this.game_masters = Internal.newMutableList();
            this.party_masters = Internal.newMutableList();
            this.ktv_masters = Internal.newMutableList();
            this.act_masters = Internal.newMutableList();
        }

        public Builder act_masters(List<ActDetail> r1) {
            Internal.checkElementsNotNull(r1);
            this.act_masters = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFirstPageMastersRes build() {
            return new GetFirstPageMastersRes(this.result, this.game_masters, this.party_masters, this.ktv_masters, this.act_masters, super.buildUnknownFields());
        }

        public Builder game_masters(List<GameMaster> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_masters = r1;
            return this;
        }

        public Builder ktv_masters(List<KtvMaster> r1) {
            Internal.checkElementsNotNull(r1);
            this.ktv_masters = r1;
            return this;
        }

        public Builder party_masters(List<PartyMaster> r1) {
            Internal.checkElementsNotNull(r1);
            this.party_masters = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetFirstPageMastersRes> r0 = ProtoAdapter.newMessageAdapter(GetFirstPageMastersRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetFirstPageMastersRes(Result r8, List<GameMaster> r9, List<PartyMaster> r10, List<KtvMaster> r11, List<ActDetail> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetFirstPageMastersRes(Result r2, List<GameMaster> r3, List<PartyMaster> r4, List<KtvMaster> r5, List<ActDetail> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.game_masters = Internal.immutableCopyOf("game_masters", r3);
        this.party_masters = Internal.immutableCopyOf("party_masters", r4);
        this.ktv_masters = Internal.immutableCopyOf("ktv_masters", r5);
        this.act_masters = Internal.immutableCopyOf("act_masters", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFirstPageMastersRes) == true) goto L8;
        return false;
    L8:
        GetFirstPageMastersRes r6 = (GetFirstPageMastersRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (this.game_masters.equals(r6.game_masters) == false) goto L21;
        if (this.party_masters.equals(r6.party_masters) == false) goto L21;
        if (this.ktv_masters.equals(r6.ktv_masters) == false) goto L21;
        if (this.act_masters.equals(r6.act_masters) == false) goto L21;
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
        int r4 = ((((((((r1 + r3) * 37) + this.game_masters.hashCode()) * 37) + this.party_masters.hashCode()) * 37) + this.ktv_masters.hashCode()) * 37) + this.act_masters.hashCode();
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
        r0.game_masters = Internal.copyOf(this.game_masters);
        r0.party_masters = Internal.copyOf(this.party_masters);
        r0.ktv_masters = Internal.copyOf(this.ktv_masters);
        r0.act_masters = Internal.copyOf(this.act_masters);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
