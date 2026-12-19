package net.ihago.money.api.medal;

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
public final class GetMedalConfsRes extends AndroidMessage<GetMedalConfsRes, Builder> {
    public static final ProtoAdapter<GetMedalConfsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetMedalConfsRes> CREATOR = null;
    public static final String DEFAULT_VERSION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.medal.MedalConf#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<MedalConf> medal_confs;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String version;

    public static final class Builder extends Message.Builder<GetMedalConfsRes, Builder> {
        public List<MedalConf> medal_confs;
        public Result result;
        public String version;

        public Builder() {
            this.medal_confs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMedalConfsRes build() {
            return new GetMedalConfsRes(this.result, this.medal_confs, this.version, super.buildUnknownFields());
        }

        public Builder medal_confs(List<MedalConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.medal_confs = r1;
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
        ProtoAdapter<GetMedalConfsRes> r0 = ProtoAdapter.newMessageAdapter(GetMedalConfsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetMedalConfsRes(Result r2, List<MedalConf> r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetMedalConfsRes(Result r2, List<MedalConf> r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.medal_confs = Internal.immutableCopyOf("medal_confs", r3);
        this.version = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMedalConfsRes) == true) goto L8;
        return false;
    L8:
        GetMedalConfsRes r6 = (GetMedalConfsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.medal_confs.equals(r6.medal_confs) == false) goto L17;
        if (Internal.equals(this.version, r6.version) == false) goto L17;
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
        int r5 = (((r1 + r4) * 37) + this.medal_confs.hashCode()) * 37;
        String r6 = this.version;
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
        r0.result = this.result;
        r0.medal_confs = Internal.copyOf(this.medal_confs);
        r0.version = this.version;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
