package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class CheckSimplePhoneVeifyCodeRsp extends AndroidMessage<CheckSimplePhoneVeifyCodeRsp, Builder> {
    public static final ProtoAdapter<CheckSimplePhoneVeifyCodeRsp> ADAPTER = null;
    public static final Parcelable.Creator<CheckSimplePhoneVeifyCodeRsp> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    public static final class Builder extends Message.Builder<CheckSimplePhoneVeifyCodeRsp, Builder> {
        public BaseRsp base;

        public Builder() {
        }

        public Builder base(BaseRsp r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CheckSimplePhoneVeifyCodeRsp build() {
            return new CheckSimplePhoneVeifyCodeRsp(this.base, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<CheckSimplePhoneVeifyCodeRsp> r0 = ProtoAdapter.newMessageAdapter(CheckSimplePhoneVeifyCodeRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CheckSimplePhoneVeifyCodeRsp(BaseRsp r2) {
        this(r2, ByteString.EMPTY);
    }

    public CheckSimplePhoneVeifyCodeRsp(BaseRsp r2, ByteString r3) {
        super(ADAPTER, r3);
        this.base = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CheckSimplePhoneVeifyCodeRsp) == true) goto L8;
        return false;
    L8:
        CheckSimplePhoneVeifyCodeRsp r6 = (CheckSimplePhoneVeifyCodeRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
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
        r0.base = this.base;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
