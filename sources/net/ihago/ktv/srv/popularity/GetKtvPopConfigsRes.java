package net.ihago.ktv.srv.popularity;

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
public final class GetKtvPopConfigsRes extends AndroidMessage<GetKtvPopConfigsRes, Builder> {
    public static final ProtoAdapter<GetKtvPopConfigsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetKtvPopConfigsRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ktv.srv.popularity.PopLevelAwardConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<PopLevelAwardConfig> pop_level_award_config;

    @WireField(adapter = "net.ihago.ktv.srv.popularity.PopStageConf#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<PopStageConf> pop_stage_conf;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetKtvPopConfigsRes, Builder> {
        public List<PopLevelAwardConfig> pop_level_award_config;
        public List<PopStageConf> pop_stage_conf;
        public Result result;

        public Builder() {
            this.pop_stage_conf = Internal.newMutableList();
            this.pop_level_award_config = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetKtvPopConfigsRes build() {
            return new GetKtvPopConfigsRes(this.result, this.pop_stage_conf, this.pop_level_award_config, super.buildUnknownFields());
        }

        public Builder pop_level_award_config(List<PopLevelAwardConfig> r1) {
            Internal.checkElementsNotNull(r1);
            this.pop_level_award_config = r1;
            return this;
        }

        public Builder pop_stage_conf(List<PopStageConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.pop_stage_conf = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetKtvPopConfigsRes> r0 = ProtoAdapter.newMessageAdapter(GetKtvPopConfigsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetKtvPopConfigsRes(Result r2, List<PopStageConf> r3, List<PopLevelAwardConfig> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetKtvPopConfigsRes(Result r2, List<PopStageConf> r3, List<PopLevelAwardConfig> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.pop_stage_conf = Internal.immutableCopyOf("pop_stage_conf", r3);
        this.pop_level_award_config = Internal.immutableCopyOf("pop_level_award_config", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetKtvPopConfigsRes) == true) goto L8;
        return false;
    L8:
        GetKtvPopConfigsRes r6 = (GetKtvPopConfigsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.pop_stage_conf.equals(r6.pop_stage_conf) == false) goto L17;
        if (this.pop_level_award_config.equals(r6.pop_level_award_config) == false) goto L17;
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
        int r4 = ((((r1 + r3) * 37) + this.pop_stage_conf.hashCode()) * 37) + this.pop_level_award_config.hashCode();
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
        r0.pop_stage_conf = Internal.copyOf(this.pop_stage_conf);
        r0.pop_level_award_config = Internal.copyOf(this.pop_level_award_config);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
