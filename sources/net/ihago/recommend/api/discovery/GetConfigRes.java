package net.ihago.recommend.api.discovery;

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
public final class GetConfigRes extends AndroidMessage<GetConfigRes, Builder> {
    public static final ProtoAdapter<GetConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.recommend.api.discovery.CountryItem#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<CountryItem> countries;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 12)
    public final List<Integer> modules;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 10)
    public final List<Integer> types;

    public static final class Builder extends Message.Builder<GetConfigRes, Builder> {
        public List<CountryItem> countries;
        public List<Integer> modules;
        public Result result;
        public List<Integer> types;

        public Builder() {
            this.types = Internal.newMutableList();
            this.countries = Internal.newMutableList();
            this.modules = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigRes build() {
            return new GetConfigRes(this.result, this.types, this.countries, this.modules, super.buildUnknownFields());
        }

        public Builder countries(List<CountryItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.countries = r1;
            return this;
        }

        public Builder modules(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.modules = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder types(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.types = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetConfigRes(Result r7, List<Integer> r8, List<CountryItem> r9, List<Integer> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetConfigRes(Result r2, List<Integer> r3, List<CountryItem> r4, List<Integer> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.types = Internal.immutableCopyOf("types", r3);
        this.countries = Internal.immutableCopyOf("countries", r4);
        this.modules = Internal.immutableCopyOf("modules", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfigRes) == true) goto L8;
        return false;
    L8:
        GetConfigRes r6 = (GetConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.types.equals(r6.types) == false) goto L19;
        if (this.countries.equals(r6.countries) == false) goto L19;
        if (this.modules.equals(r6.modules) == false) goto L19;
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
        int r4 = ((((((r1 + r3) * 37) + this.types.hashCode()) * 37) + this.countries.hashCode()) * 37) + this.modules.hashCode();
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
        r0.types = Internal.copyOf(this.types);
        r0.countries = Internal.copyOf(this.countries);
        r0.modules = Internal.copyOf(this.modules);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
