package net.ihago.money.api.vipid;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetLevelConfRes extends AndroidMessage<GetLevelConfRes, Builder> {
    public static final ProtoAdapter<GetLevelConfRes> ADAPTER = null;
    public static final Parcelable.Creator<GetLevelConfRes> CREATOR = null;
    public static final String DEFAULT_VERSION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.vipid.LevelConfItem#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Map<Long, LevelConfItem> level_configs;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String version;

    public static final class Builder extends Message.Builder<GetLevelConfRes, Builder> {
        public Map<Long, LevelConfItem> level_configs;
        public Result result;
        public String version;

        public Builder() {
            this.level_configs = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetLevelConfRes build() {
            return new GetLevelConfRes(this.result, this.version, this.level_configs, super.buildUnknownFields());
        }

        public Builder level_configs(Map<Long, LevelConfItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.level_configs = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder version(String r1) {
            this.version = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetLevelConfRes> r0 = ProtoAdapter.newMessageAdapter(GetLevelConfRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetLevelConfRes(Result r2, String r3, Map<Long, LevelConfItem> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetLevelConfRes(Result r2, String r3, Map<Long, LevelConfItem> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.version = r3;
        this.level_configs = Internal.immutableCopyOf("level_configs", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetLevelConfRes) == true) goto L8;
        return false;
    L8:
        GetLevelConfRes r6 = (GetLevelConfRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.version, r6.version) == false) goto L17;
        if (this.level_configs.equals(r6.level_configs) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.version;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.level_configs.hashCode();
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
        r0.result = this.result;
        r0.version = this.version;
        r0.level_configs = Internal.copyOf(this.level_configs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
