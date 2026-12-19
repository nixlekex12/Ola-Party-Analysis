package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.Map;
import net.ihago.base.tag.Tag;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetActivityConfigRes extends AndroidMessage<GetActivityConfigRes, Builder> {
    public static final ProtoAdapter<GetActivityConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetActivityConfigRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.Activity#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, Activity> config;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.base.tag.Tag#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, Tag> tags;

    public static final class Builder extends Message.Builder<GetActivityConfigRes, Builder> {
        public Map<String, Activity> config;
        public Result result;
        public Map<String, Tag> tags;

        public Builder() {
            this.config = Internal.newMutableMap();
            this.tags = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetActivityConfigRes build() {
            return new GetActivityConfigRes(this.result, this.config, this.tags, super.buildUnknownFields());
        }

        public Builder config(Map<String, Activity> r1) {
            Internal.checkElementsNotNull(r1);
            this.config = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tags(Map<String, Tag> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetActivityConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetActivityConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetActivityConfigRes(Result r2, Map<String, Activity> r3, Map<String, Tag> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetActivityConfigRes(Result r2, Map<String, Activity> r3, Map<String, Tag> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.config = Internal.immutableCopyOf("config", r3);
        this.tags = Internal.immutableCopyOf("tags", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetActivityConfigRes) == true) goto L8;
        return false;
    L8:
        GetActivityConfigRes r6 = (GetActivityConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.config.equals(r6.config) == false) goto L17;
        if (this.tags.equals(r6.tags) == false) goto L17;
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
        int r4 = ((((r1 + r3) * 37) + this.config.hashCode()) * 37) + this.tags.hashCode();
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
        r0.config = Internal.copyOf(this.config);
        r0.tags = Internal.copyOf(this.tags);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
