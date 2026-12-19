package net.ihago.ymicro.api.hmmatch;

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
public final class GetRecommendFilterConfRes extends AndroidMessage<GetRecommendFilterConfRes, Builder> {
    public static final ProtoAdapter<GetRecommendFilterConfRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRecommendFilterConfRes> CREATOR = null;
    public static final Integer DEFAULT_MAX_AGE = null;
    public static final Integer DEFAULT_MIN_AGE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.api.hmmatch.LocationInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 14)
    public final List<LocationInfo> all_locations;

    @WireField(adapter = "net.ihago.ymicro.api.hmmatch.LocationInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<LocationInfo> hot_locations;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer max_age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer min_age;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 12)
    public final List<Integer> tags;

    public static final class Builder extends Message.Builder<GetRecommendFilterConfRes, Builder> {
        public List<LocationInfo> all_locations;
        public List<LocationInfo> hot_locations;
        public int max_age;
        public int min_age;
        public Result result;
        public List<Integer> tags;

        public Builder() {
            this.tags = Internal.newMutableList();
            this.hot_locations = Internal.newMutableList();
            this.all_locations = Internal.newMutableList();
        }

        public Builder all_locations(List<LocationInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.all_locations = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRecommendFilterConfRes build() {
            return new GetRecommendFilterConfRes(this.result, Integer.valueOf(this.min_age), Integer.valueOf(this.max_age), this.tags, this.hot_locations, this.all_locations, super.buildUnknownFields());
        }

        public Builder hot_locations(List<LocationInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.hot_locations = r1;
            return this;
        }

        public Builder max_age(Integer r1) {
            this.max_age = r1.intValue();
            return this;
        }

        public Builder min_age(Integer r1) {
            this.min_age = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tags(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRecommendFilterConfRes> r0 = ProtoAdapter.newMessageAdapter(GetRecommendFilterConfRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MIN_AGE = 0;
        DEFAULT_MAX_AGE = 0;
    }

    public GetRecommendFilterConfRes(Result r9, Integer r10, Integer r11, List<Integer> r12, List<LocationInfo> r13, List<LocationInfo> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetRecommendFilterConfRes(Result r2, Integer r3, Integer r4, List<Integer> r5, List<LocationInfo> r6, List<LocationInfo> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.min_age = r3;
        this.max_age = r4;
        this.tags = Internal.immutableCopyOf("tags", r5);
        this.hot_locations = Internal.immutableCopyOf("hot_locations", r6);
        this.all_locations = Internal.immutableCopyOf("all_locations", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRecommendFilterConfRes) == true) goto L8;
        return false;
    L8:
        GetRecommendFilterConfRes r6 = (GetRecommendFilterConfRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.min_age, r6.min_age) == false) goto L23;
        if (Internal.equals(this.max_age, r6.max_age) == false) goto L23;
        if (this.tags.equals(r6.tags) == false) goto L23;
        if (this.hot_locations.equals(r6.hot_locations) == false) goto L23;
        if (this.all_locations.equals(r6.all_locations) == false) goto L23;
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
        Integer r6 = this.min_age;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.max_age;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((((((r8 + r3) * 37) + this.tags.hashCode()) * 37) + this.hot_locations.hashCode()) * 37) + this.all_locations.hashCode();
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
        r0.min_age = this.min_age.intValue();
        r0.max_age = this.max_age.intValue();
        r0.tags = Internal.copyOf(this.tags);
        r0.hot_locations = Internal.copyOf(this.hot_locations);
        r0.all_locations = Internal.copyOf(this.all_locations);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
