package net.ihago.money.api.privilege;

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
public final class GetGiftEffectConfsRes extends AndroidMessage<GetGiftEffectConfsRes, Builder> {
    public static final ProtoAdapter<GetGiftEffectConfsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGiftEffectConfsRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.privilege.GiftEffectConf#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<GiftEffectConf> effect_confs;

    @WireField(adapter = "net.ihago.money.api.privilege.GiftDiamondLevelConf#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<GiftDiamondLevelConf> level_confs;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetGiftEffectConfsRes, Builder> {
        public List<GiftEffectConf> effect_confs;
        public List<GiftDiamondLevelConf> level_confs;
        public Result result;

        public Builder() {
            this.effect_confs = Internal.newMutableList();
            this.level_confs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGiftEffectConfsRes build() {
            return new GetGiftEffectConfsRes(this.result, this.effect_confs, this.level_confs, super.buildUnknownFields());
        }

        public Builder effect_confs(List<GiftEffectConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.effect_confs = r1;
            return this;
        }

        public Builder level_confs(List<GiftDiamondLevelConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.level_confs = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGiftEffectConfsRes> r0 = ProtoAdapter.newMessageAdapter(GetGiftEffectConfsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGiftEffectConfsRes(Result r2, List<GiftEffectConf> r3, List<GiftDiamondLevelConf> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetGiftEffectConfsRes(Result r2, List<GiftEffectConf> r3, List<GiftDiamondLevelConf> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.effect_confs = Internal.immutableCopyOf("effect_confs", r3);
        this.level_confs = Internal.immutableCopyOf("level_confs", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGiftEffectConfsRes) == true) goto L8;
        return false;
    L8:
        GetGiftEffectConfsRes r6 = (GetGiftEffectConfsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.effect_confs.equals(r6.effect_confs) == false) goto L17;
        if (this.level_confs.equals(r6.level_confs) == false) goto L17;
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
        int r4 = ((((r1 + r3) * 37) + this.effect_confs.hashCode()) * 37) + this.level_confs.hashCode();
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
        r0.effect_confs = Internal.copyOf(this.effect_confs);
        r0.level_confs = Internal.copyOf(this.level_confs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
