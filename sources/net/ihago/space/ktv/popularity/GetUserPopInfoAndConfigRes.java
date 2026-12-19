package net.ihago.space.ktv.popularity;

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
public final class GetUserPopInfoAndConfigRes extends AndroidMessage<GetUserPopInfoAndConfigRes, Builder> {
    public static final ProtoAdapter<GetUserPopInfoAndConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserPopInfoAndConfigRes> CREATOR = null;
    public static final Long DEFAULT_CURRENT_POP = null;
    public static final String DEFAULT_POP_LINK = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long current_pop;

    @WireField(adapter = "net.ihago.space.ktv.popularity.PolLevelConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<PolLevelConfig> level_score_configs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String pop_link;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetUserPopInfoAndConfigRes, Builder> {
        public long current_pop;
        public List<PolLevelConfig> level_score_configs;
        public String pop_link;
        public Result result;

        public Builder() {
            this.level_score_configs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserPopInfoAndConfigRes build() {
            return new GetUserPopInfoAndConfigRes(this.result, Long.valueOf(this.current_pop), this.level_score_configs, this.pop_link, super.buildUnknownFields());
        }

        public Builder current_pop(Long r3) {
            this.current_pop = r3.longValue();
            return this;
        }

        public Builder level_score_configs(List<PolLevelConfig> r1) {
            Internal.checkElementsNotNull(r1);
            this.level_score_configs = r1;
            return this;
        }

        public Builder pop_link(String r1) {
            this.pop_link = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserPopInfoAndConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetUserPopInfoAndConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CURRENT_POP = 0L;
    }

    public GetUserPopInfoAndConfigRes(Result r7, Long r8, List<PolLevelConfig> r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetUserPopInfoAndConfigRes(Result r2, Long r3, List<PolLevelConfig> r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.current_pop = r3;
        this.level_score_configs = Internal.immutableCopyOf("level_score_configs", r4);
        this.pop_link = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserPopInfoAndConfigRes) == true) goto L8;
        return false;
    L8:
        GetUserPopInfoAndConfigRes r6 = (GetUserPopInfoAndConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.current_pop, r6.current_pop) == false) goto L19;
        if (this.level_score_configs.equals(r6.level_score_configs) == false) goto L19;
        if (Internal.equals(this.pop_link, r6.pop_link) == false) goto L19;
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
        Long r6 = this.current_pop;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.level_score_configs.hashCode()) * 37;
        String r9 = this.pop_link;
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
        r0.current_pop = this.current_pop.longValue();
        r0.level_score_configs = Internal.copyOf(this.level_score_configs);
        r0.pop_link = this.pop_link;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
