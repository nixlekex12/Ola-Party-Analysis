package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetAllTagRes extends AndroidMessage<GetAllTagRes, Builder> {
    public static final ProtoAdapter<GetAllTagRes> ADAPTER = null;
    public static final Parcelable.Creator<GetAllTagRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> sortOperTags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> sortTags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final Map<String, String> tagIconMap;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> tagMap;

    public static final class Builder extends Message.Builder<GetAllTagRes, Builder> {
        public Result result;
        public List<String> sortOperTags;
        public List<String> sortTags;
        public Map<String, String> tagIconMap;
        public Map<String, String> tagMap;

        public Builder() {
            this.tagMap = Internal.newMutableMap();
            this.sortTags = Internal.newMutableList();
            this.sortOperTags = Internal.newMutableList();
            this.tagIconMap = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAllTagRes build() {
            return new GetAllTagRes(this.result, this.tagMap, this.sortTags, this.sortOperTags, this.tagIconMap, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder sortOperTags(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.sortOperTags = r1;
            return this;
        }

        public Builder sortTags(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.sortTags = r1;
            return this;
        }

        public Builder tagIconMap(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.tagIconMap = r1;
            return this;
        }

        public Builder tagMap(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.tagMap = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetAllTagRes> r0 = ProtoAdapter.newMessageAdapter(GetAllTagRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetAllTagRes(Result r8, Map<String, String> r9, List<String> r10, List<String> r11, Map<String, String> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetAllTagRes(Result r2, Map<String, String> r3, List<String> r4, List<String> r5, Map<String, String> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.tagMap = Internal.immutableCopyOf("tagMap", r3);
        this.sortTags = Internal.immutableCopyOf("sortTags", r4);
        this.sortOperTags = Internal.immutableCopyOf("sortOperTags", r5);
        this.tagIconMap = Internal.immutableCopyOf("tagIconMap", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAllTagRes) == true) goto L8;
        return false;
    L8:
        GetAllTagRes r6 = (GetAllTagRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (this.tagMap.equals(r6.tagMap) == false) goto L21;
        if (this.sortTags.equals(r6.sortTags) == false) goto L21;
        if (this.sortOperTags.equals(r6.sortOperTags) == false) goto L21;
        if (this.tagIconMap.equals(r6.tagIconMap) == false) goto L21;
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
        int r4 = ((((((((r1 + r3) * 37) + this.tagMap.hashCode()) * 37) + this.sortTags.hashCode()) * 37) + this.sortOperTags.hashCode()) * 37) + this.tagIconMap.hashCode();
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
        r0.tagMap = Internal.copyOf(this.tagMap);
        r0.sortTags = Internal.copyOf(this.sortTags);
        r0.sortOperTags = Internal.copyOf(this.sortOperTags);
        r0.tagIconMap = Internal.copyOf(this.tagIconMap);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
