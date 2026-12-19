package com.yy.liveplatform.proto.nano;

import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.a;
import com.google.protobuf.nano.f;
import com.google.protobuf.nano.h;
import com.google.protobuf.nano.k;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public interface LpfMedia {

    public static final class ChangeLiveRoomTypeReq extends h {
        private static volatile ChangeLiveRoomTypeReq[] _emptyArray;
        public int positionStretchType;
        public long sid;
        public int targetLiveBzType;

        public ChangeLiveRoomTypeReq() {
            clear();
        }

        public static ChangeLiveRoomTypeReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ChangeLiveRoomTypeReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ChangeLiveRoomTypeReq parseFrom(a r1) throws IOException {
            return new ChangeLiveRoomTypeReq().mergeFrom(r1);
        }

        public static ChangeLiveRoomTypeReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ChangeLiveRoomTypeReq) h.mergeFrom(new ChangeLiveRoomTypeReq(), r1);
        }

        public ChangeLiveRoomTypeReq clear() {
            this.sid = 0;
            this.targetLiveBzType = 0;
            this.positionStretchType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            int r2 = this.targetLiveBzType;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        L8:
            int r3 = this.positionStretchType;
            if (r3 != 0) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ChangeLiveRoomTypeReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.targetLiveBzType = r3.readInt32();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.positionStretchType = r3.readInt32();
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            int r1 = this.targetLiveBzType;
            if (r1 == 0) goto L8;
            r6.writeInt32(2, r1);
        L8:
            int r2 = this.positionStretchType;
            if (r2 == 0) goto L11;
            r6.writeInt32(3, r2);
        L11:
            super.writeTo(r6);
        }
    }

    public static final class ChangeLiveRoomTypeResp extends h {
        private static volatile ChangeLiveRoomTypeResp[] _emptyArray;
        public int code;
        public String message;

        public ChangeLiveRoomTypeResp() {
            clear();
        }

        public static ChangeLiveRoomTypeResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ChangeLiveRoomTypeResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ChangeLiveRoomTypeResp parseFrom(a r1) throws IOException {
            return new ChangeLiveRoomTypeResp().mergeFrom(r1);
        }

        public static ChangeLiveRoomTypeResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ChangeLiveRoomTypeResp) h.mergeFrom(new ChangeLiveRoomTypeResp(), r1);
        }

        public ChangeLiveRoomTypeResp clear() {
            this.code = 0;
            this.message = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ChangeLiveRoomTypeResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            super.writeTo(r3);
        }
    }

    public static final class CheckLivePermissionReq extends h {
        private static volatile CheckLivePermissionReq[] _emptyArray;
        public int liveBzType;

        public CheckLivePermissionReq() {
            clear();
        }

        public static CheckLivePermissionReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new CheckLivePermissionReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static CheckLivePermissionReq parseFrom(a r1) throws IOException {
            return new CheckLivePermissionReq().mergeFrom(r1);
        }

        public static CheckLivePermissionReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (CheckLivePermissionReq) h.mergeFrom(new CheckLivePermissionReq(), r1);
        }

        public CheckLivePermissionReq clear() {
            this.liveBzType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.liveBzType;
            if (r1 != 0) goto L5;
            return r0;
        L5:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public CheckLivePermissionReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L10;
            if (r0 != 8) goto L7;
            this.liveBzType = r3.readInt32();
            goto L2
        L7:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L10:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.liveBzType;
            if (r0 == 0) goto L5;
            r3.writeInt32(1, r0);
        L5:
            super.writeTo(r3);
        }
    }

    public static final class CheckLivePermissionResp extends h {
        private static volatile CheckLivePermissionResp[] _emptyArray;
        public int code;
        public String extend;
        public String message;
        public int result;

        public CheckLivePermissionResp() {
            clear();
        }

        public static CheckLivePermissionResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new CheckLivePermissionResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static CheckLivePermissionResp parseFrom(a r1) throws IOException {
            return new CheckLivePermissionResp().mergeFrom(r1);
        }

        public static CheckLivePermissionResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (CheckLivePermissionResp) h.mergeFrom(new CheckLivePermissionResp(), r1);
        }

        public CheckLivePermissionResp clear() {
            this.code = 0;
            this.message = "";
            this.result = 0;
            this.extend = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            int r2 = this.result;
            if (r2 == 0) goto L12;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(3, r2);
        L12:
            if (this.extend.equals("") == false) goto L14;
            return r0;
        L14:
            return r0 + CodedOutputByteBufferNano.computeStringSize(4, this.extend);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public CheckLivePermissionResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L19;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.result = r3.readInt32();
            goto L2
        L11:
            if (r0 != 34) goto L13;
            this.extend = r3.readString();
            goto L2
        L13:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L19:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r4.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r4.writeString(2, this.message);
        L8:
            int r1 = this.result;
            if (r1 == 0) goto L12;
            r4.writeInt32(3, r1);
        L12:
            if (this.extend.equals("") == true) goto L14;
            r4.writeString(4, this.extend);
        L14:
            super.writeTo(r4);
        }
    }

    public static final class EndLiveReq extends h {
        private static volatile EndLiveReq[] _emptyArray;
        public String extend;
        public long sid;

        public EndLiveReq() {
            clear();
        }

        public static EndLiveReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new EndLiveReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static EndLiveReq parseFrom(a r1) throws IOException {
            return new EndLiveReq().mergeFrom(r1);
        }

        public static EndLiveReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (EndLiveReq) h.mergeFrom(new EndLiveReq(), r1);
        }

        public EndLiveReq clear() {
            this.extend = "";
            this.sid = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            if (this.extend.equals("") == true) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(1, this.extend);
        L5:
            long r1 = this.sid;
            if (r1 != 0) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(2, r1);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public EndLiveReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 10) goto L7;
            this.extend = r3.readString();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.sid = r3.readInt64();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            if (this.extend.equals("") == true) goto L5;
            r6.writeString(1, this.extend);
        L5:
            long r0 = this.sid;
            if (r0 == 0) goto L8;
            r6.writeInt64(2, r0);
        L8:
            super.writeTo(r6);
        }
    }

    public static final class EndLiveResp extends h {
        private static volatile EndLiveResp[] _emptyArray;
        public int code;
        public String extend;
        public long liveHistoryId;
        public String message;

        public EndLiveResp() {
            clear();
        }

        public static EndLiveResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new EndLiveResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static EndLiveResp parseFrom(a r1) throws IOException {
            return new EndLiveResp().mergeFrom(r1);
        }

        public static EndLiveResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (EndLiveResp) h.mergeFrom(new EndLiveResp(), r1);
        }

        public EndLiveResp clear() {
            this.code = 0;
            this.message = "";
            this.extend = "";
            this.liveHistoryId = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L9;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L9:
            if (this.extend.equals("") == true) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(3, this.extend);
        L11:
            long r2 = this.liveHistoryId;
            if (r2 != 0) goto L14;
            return r0;
        L14:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(4, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public EndLiveResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L19;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            this.extend = r3.readString();
            goto L2
        L11:
            if (r0 != 32) goto L13;
            this.liveHistoryId = r3.readInt64();
            goto L2
        L13:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L19:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r6.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L9;
            r6.writeString(2, this.message);
        L9:
            if (this.extend.equals("") == true) goto L11;
            r6.writeString(3, this.extend);
        L11:
            long r1 = this.liveHistoryId;
            if (r1 == 0) goto L14;
            r6.writeInt64(4, r1);
        L14:
            super.writeTo(r6);
        }
    }

    public static final class GetLiveTokenReq extends h {
        private static volatile GetLiveTokenReq[] _emptyArray;
        public int mediaType;
        public long sid;

        public GetLiveTokenReq() {
            clear();
        }

        public static GetLiveTokenReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetLiveTokenReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetLiveTokenReq parseFrom(a r1) throws IOException {
            return new GetLiveTokenReq().mergeFrom(r1);
        }

        public static GetLiveTokenReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetLiveTokenReq) h.mergeFrom(new GetLiveTokenReq(), r1);
        }

        public GetLiveTokenReq clear() {
            this.sid = 0;
            this.mediaType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            int r2 = this.mediaType;
            if (r2 != 0) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetLiveTokenReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L22;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            int r1 = r3.readInt32();
            if (r1 == 0) goto L20;
            if (r1 == 1) goto L20;
            if (r1 == 2) goto L20;
            if (r1 != 3) goto L2;
        L20:
            this.mediaType = r1;
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L22:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            int r1 = this.mediaType;
            if (r1 == 0) goto L8;
            r6.writeInt32(2, r1);
        L8:
            super.writeTo(r6);
        }
    }

    public static final class GetLiveTokenResp extends h {
        private static volatile GetLiveTokenResp[] _emptyArray;
        public int code;
        public String message;
        public String token;

        public GetLiveTokenResp() {
            clear();
        }

        public static GetLiveTokenResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetLiveTokenResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetLiveTokenResp parseFrom(a r1) throws IOException {
            return new GetLiveTokenResp().mergeFrom(r1);
        }

        public static GetLiveTokenResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetLiveTokenResp) h.mergeFrom(new GetLiveTokenResp(), r1);
        }

        public GetLiveTokenResp clear() {
            this.code = 0;
            this.message = "";
            this.token = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L9;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L9:
            if (this.token.equals("") == false) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeStringSize(3, this.token);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetLiveTokenResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            this.token = r3.readString();
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r4.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L9;
            r4.writeString(2, this.message);
        L9:
            if (this.token.equals("") == true) goto L11;
            r4.writeString(3, this.token);
        L11:
            super.writeTo(r4);
        }
    }

    public static final class LiveHeartbeatReq extends h {
        private static volatile LiveHeartbeatReq[] _emptyArray;
        public int clientStreamStatus;
        public long sid;

        public LiveHeartbeatReq() {
            clear();
        }

        public static LiveHeartbeatReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LiveHeartbeatReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LiveHeartbeatReq parseFrom(a r1) throws IOException {
            return new LiveHeartbeatReq().mergeFrom(r1);
        }

        public static LiveHeartbeatReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LiveHeartbeatReq) h.mergeFrom(new LiveHeartbeatReq(), r1);
        }

        public LiveHeartbeatReq clear() {
            this.sid = 0;
            this.clientStreamStatus = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            int r2 = this.clientStreamStatus;
            if (r2 != 0) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LiveHeartbeatReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L20;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            int r1 = r3.readInt32();
            if (r1 == 0) goto L18;
            if (r1 == 1) goto L18;
            if (r1 != 2) goto L2;
        L18:
            this.clientStreamStatus = r1;
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L20:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            int r1 = this.clientStreamStatus;
            if (r1 == 0) goto L8;
            r6.writeInt32(2, r1);
        L8:
            super.writeTo(r6);
        }
    }

    public static final class LiveHeartbeatResp extends h {
        private static volatile LiveHeartbeatResp[] _emptyArray;
        public int code;
        public int liveCheckResult;
        public int liveInterconnectCheckResult;
        public String message;

        public LiveHeartbeatResp() {
            clear();
        }

        public static LiveHeartbeatResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LiveHeartbeatResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LiveHeartbeatResp parseFrom(a r1) throws IOException {
            return new LiveHeartbeatResp().mergeFrom(r1);
        }

        public static LiveHeartbeatResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LiveHeartbeatResp) h.mergeFrom(new LiveHeartbeatResp(), r1);
        }

        public LiveHeartbeatResp clear() {
            this.code = 0;
            this.message = "";
            this.liveCheckResult = 0;
            this.liveInterconnectCheckResult = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            int r2 = this.liveCheckResult;
            if (r2 == 0) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(3, r2);
        L11:
            int r3 = this.liveInterconnectCheckResult;
            if (r3 != 0) goto L14;
            return r0;
        L14:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(4, r3);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LiveHeartbeatResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L19;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.liveCheckResult = r3.readInt32();
            goto L2
        L11:
            if (r0 != 32) goto L13;
            this.liveInterconnectCheckResult = r3.readInt32();
            goto L2
        L13:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L19:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            int r1 = this.liveCheckResult;
            if (r1 == 0) goto L11;
            r3.writeInt32(3, r1);
        L11:
            int r2 = this.liveInterconnectCheckResult;
            if (r2 == 0) goto L14;
            r3.writeInt32(4, r2);
        L14:
            super.writeTo(r3);
        }
    }

    public static final class StartLiveReq extends h {
        private static volatile StartLiveReq[] _emptyArray;
        public String extend;
        public int interconnectPosition;
        public int liveBzType;
        public int mediaType;
        public long sid;
        public String title;
        public String uploadCoverUrl;

        public StartLiveReq() {
            clear();
        }

        public static StartLiveReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new StartLiveReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static StartLiveReq parseFrom(a r1) throws IOException {
            return new StartLiveReq().mergeFrom(r1);
        }

        public static StartLiveReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (StartLiveReq) h.mergeFrom(new StartLiveReq(), r1);
        }

        public StartLiveReq clear() {
            this.title = "";
            this.uploadCoverUrl = "";
            this.extend = "";
            this.liveBzType = 0;
            this.mediaType = 0;
            this.interconnectPosition = 0;
            this.sid = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            if (this.title.equals("") == true) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(1, this.title);
        L6:
            if (this.uploadCoverUrl.equals("") == true) goto L9;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.uploadCoverUrl);
        L9:
            if (this.extend.equals("") == true) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(3, this.extend);
        L11:
            int r1 = this.liveBzType;
            if (r1 == 0) goto L14;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(4, r1);
        L14:
            int r2 = this.mediaType;
            if (r2 == 0) goto L17;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(5, r2);
        L17:
            int r3 = this.interconnectPosition;
            if (r3 == 0) goto L20;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(6, r3);
        L20:
            long r4 = this.sid;
            if (r4 != 0) goto L23;
            return r0;
        L23:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(7, r4);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public StartLiveReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L37;
            if (r0 != 10) goto L7;
            this.title = r3.readString();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.uploadCoverUrl = r3.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            this.extend = r3.readString();
            goto L2
        L11:
            if (r0 != 32) goto L13;
            this.liveBzType = r3.readInt32();
            goto L2
        L13:
            if (r0 != 40) goto L15;
            int r1 = r3.readInt32();
            if (r1 == 0) goto L32;
            if (r1 == 1) goto L32;
            if (r1 == 2) goto L32;
            if (r1 != 3) goto L2;
        L32:
            this.mediaType = r1;
            goto L2
        L15:
            if (r0 != 48) goto L17;
            this.interconnectPosition = r3.readInt32();
            goto L2
        L17:
            if (r0 != 56) goto L19;
            this.sid = r3.readInt64();
            goto L2
        L19:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L37:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            if (this.title.equals("") == true) goto L6;
            r6.writeString(1, this.title);
        L6:
            if (this.uploadCoverUrl.equals("") == true) goto L9;
            r6.writeString(2, this.uploadCoverUrl);
        L9:
            if (this.extend.equals("") == true) goto L11;
            r6.writeString(3, this.extend);
        L11:
            int r0 = this.liveBzType;
            if (r0 == 0) goto L14;
            r6.writeInt32(4, r0);
        L14:
            int r1 = this.mediaType;
            if (r1 == 0) goto L17;
            r6.writeInt32(5, r1);
        L17:
            int r2 = this.interconnectPosition;
            if (r2 == 0) goto L20;
            r6.writeInt32(6, r2);
        L20:
            long r3 = this.sid;
            if (r3 == 0) goto L23;
            r6.writeInt64(7, r3);
        L23:
            super.writeTo(r6);
        }
    }

    public static final class StartLiveResp extends h {
        private static volatile StartLiveResp[] _emptyArray;
        public int code;
        public String extend;
        public int liveBzType;
        public long liveHistoryId;
        public long liveStartTime;
        public String message;
        public String[] pushCDNUrl;
        public long sid;
        public String token;

        public StartLiveResp() {
            clear();
        }

        public static StartLiveResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new StartLiveResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static StartLiveResp parseFrom(a r1) throws IOException {
            return new StartLiveResp().mergeFrom(r1);
        }

        public static StartLiveResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (StartLiveResp) h.mergeFrom(new StartLiveResp(), r1);
        }

        public StartLiveResp clear() {
            this.code = 0;
            this.message = "";
            this.token = "";
            this.sid = 0;
            this.liveStartTime = 0;
            this.extend = "";
            this.liveBzType = 0;
            this.liveHistoryId = 0;
            this.pushCDNUrl = k.EMPTY_STRING_ARRAY;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L9;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L9:
            if (this.token.equals("") == true) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(3, this.token);
        L11:
            long r4 = this.sid;
            if (r4 == 0) goto L14;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(4, r4);
        L14:
            long r5 = this.liveStartTime;
            if (r5 == 0) goto L18;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(5, r5);
        L18:
            if (this.extend.equals("") == true) goto L20;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(6, this.extend);
        L20:
            int r2 = this.liveBzType;
            if (r2 == 0) goto L23;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(7, r2);
        L23:
            long r3 = this.liveHistoryId;
            if (r3 == 0) goto L26;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(8, r3);
        L26:
            String[] r6 = this.pushCDNUrl;
            if (r6 != null) goto L29;
            return r0;
        L29:
            if (r6.length <= 0) goto L43;
            int r7 = 0;
            int r8 = 0;
            int r9 = 0;
        L31:
            String[] r10 = this.pushCDNUrl;
            if (r7 >= r10.length) goto L38;
            String r11 = r10[r7];
            if (r11 == null) goto L36;
            r9 = r9 + 1;
            r8 = r8 + CodedOutputByteBufferNano.computeStringSizeNoTag(r11);
        L36:
            r7 = r7 + 1;
            goto L31
        L38:
            return (r0 + r8) + (r9 * 1);
        L43:
            return r0;
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public StartLiveResp mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L44;
            if (r0 != 8) goto L7;
            this.code = r6.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r6.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            this.token = r6.readString();
            goto L2
        L11:
            if (r0 != 32) goto L13;
            this.sid = r6.readInt64();
            goto L2
        L13:
            if (r0 != 40) goto L15;
            this.liveStartTime = r6.readInt64();
            goto L2
        L15:
            if (r0 != 50) goto L17;
            this.extend = r6.readString();
            goto L2
        L17:
            if (r0 != 56) goto L19;
            this.liveBzType = r6.readInt32();
            goto L2
        L19:
            if (r0 != 64) goto L21;
            this.liveHistoryId = r6.readInt64();
            goto L2
        L21:
            if (r0 != 74) goto L23;
            int r1 = k.getRepeatedFieldArrayLength(r6, 74);
            String[] r2 = this.pushCDNUrl;
            if (r2 != null) goto L28;
            int r3 = 0;
        L29:
            int r4 = r1 + r3;
            String[] r5 = new String[r4];
            if (r3 == 0) goto L33;
            System.arraycopy(r2, 0, r5, 0, r3);
        L33:
            if (r3 >= (r4 - 1)) goto L35;
            r5[r3] = r6.readString();
            r6.readTag();
            r3 = r3 + 1;
            goto L33
        L35:
            r5[r3] = r6.readString();
            this.pushCDNUrl = r5;
            goto L2
        L28:
            r3 = r2.length;
            goto L29
        L23:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L44:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r7) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r7.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L9;
            r7.writeString(2, this.message);
        L9:
            if (this.token.equals("") == true) goto L11;
            r7.writeString(3, this.token);
        L11:
            long r2 = this.sid;
            if (r2 == 0) goto L14;
            r7.writeInt64(4, r2);
        L14:
            long r3 = this.liveStartTime;
            if (r3 == 0) goto L18;
            r7.writeInt64(5, r3);
        L18:
            if (this.extend.equals("") == true) goto L20;
            r7.writeString(6, this.extend);
        L20:
            int r1 = this.liveBzType;
            if (r1 == 0) goto L23;
            r7.writeInt32(7, r1);
        L23:
            long r4 = this.liveHistoryId;
            if (r4 == 0) goto L26;
            r7.writeInt64(8, r4);
        L26:
            String[] r5 = this.pushCDNUrl;
            if (r5 != null) goto L29;
        L37:
            super.writeTo(r7);
            return;
        L29:
            if (r5.length <= 0) goto L37;
            int r6 = 0;
        L31:
            String[] r8 = this.pushCDNUrl;
            if (r6 >= r8.length) goto L37;
            String r9 = r8[r6];
            if (r9 == null) goto L36;
            r7.writeString(9, r9);
        L36:
            r6 = r6 + 1;
            goto L31
        }
    }

    public static final class StreamPushCDNReq extends h {
        private static volatile StreamPushCDNReq[] _emptyArray;
        public LpfHeartbeat.ConfigMediaParam configMediaParam;
        public int mediaType;
        public String streamRoomId;

        public StreamPushCDNReq() {
            clear();
        }

        public static StreamPushCDNReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new StreamPushCDNReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static StreamPushCDNReq parseFrom(a r1) throws IOException {
            return new StreamPushCDNReq().mergeFrom(r1);
        }

        public static StreamPushCDNReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (StreamPushCDNReq) h.mergeFrom(new StreamPushCDNReq(), r1);
        }

        public StreamPushCDNReq clear() {
            this.streamRoomId = "";
            this.mediaType = 0;
            this.configMediaParam = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            if (this.streamRoomId.equals("") == true) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(1, this.streamRoomId);
        L5:
            int r1 = this.mediaType;
            if (r1 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(2, r1);
        L8:
            LpfHeartbeat.ConfigMediaParam r2 = this.configMediaParam;
            if (r2 != null) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeMessageSize(3, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public StreamPushCDNReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L28;
            if (r0 != 10) goto L7;
            this.streamRoomId = r3.readString();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            int r1 = r3.readInt32();
            if (r1 == 0) goto L26;
            if (r1 == 1) goto L26;
            if (r1 == 2) goto L26;
            if (r1 != 3) goto L2;
        L26:
            this.mediaType = r1;
            goto L2
        L9:
            if (r0 != 26) goto L11;
            if (this.configMediaParam != null) goto L16;
            this.configMediaParam = new LpfHeartbeat.ConfigMediaParam();
        L16:
            r3.readMessage(this.configMediaParam);
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L28:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            if (this.streamRoomId.equals("") == true) goto L5;
            r3.writeString(1, this.streamRoomId);
        L5:
            int r0 = this.mediaType;
            if (r0 == 0) goto L8;
            r3.writeInt32(2, r0);
        L8:
            LpfHeartbeat.ConfigMediaParam r1 = this.configMediaParam;
            if (r1 == null) goto L11;
            r3.writeMessage(3, r1);
        L11:
            super.writeTo(r3);
        }
    }

    public static final class StreamPushCDNResp extends h {
        private static volatile StreamPushCDNResp[] _emptyArray;
        public int code;
        public String message;

        public StreamPushCDNResp() {
            clear();
        }

        public static StreamPushCDNResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new StreamPushCDNResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static StreamPushCDNResp parseFrom(a r1) throws IOException {
            return new StreamPushCDNResp().mergeFrom(r1);
        }

        public static StreamPushCDNResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (StreamPushCDNResp) h.mergeFrom(new StreamPushCDNResp(), r1);
        }

        public StreamPushCDNResp clear() {
            this.code = 0;
            this.message = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public StreamPushCDNResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            super.writeTo(r3);
        }
    }

    public static final class StreamStopCDNReq extends h {
        private static volatile StreamStopCDNReq[] _emptyArray;
        public String streamRoomId;

        public StreamStopCDNReq() {
            clear();
        }

        public static StreamStopCDNReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new StreamStopCDNReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static StreamStopCDNReq parseFrom(a r1) throws IOException {
            return new StreamStopCDNReq().mergeFrom(r1);
        }

        public static StreamStopCDNReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (StreamStopCDNReq) h.mergeFrom(new StreamStopCDNReq(), r1);
        }

        public StreamStopCDNReq clear() {
            this.streamRoomId = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            if (this.streamRoomId.equals("") == false) goto L5;
            return r0;
        L5:
            return r0 + CodedOutputByteBufferNano.computeStringSize(1, this.streamRoomId);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public StreamStopCDNReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L10;
            if (r0 != 10) goto L7;
            this.streamRoomId = r3.readString();
            goto L2
        L7:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L10:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            if (this.streamRoomId.equals("") == true) goto L5;
            r3.writeString(1, this.streamRoomId);
        L5:
            super.writeTo(r3);
        }
    }

    public static final class StreamStopCDNResp extends h {
        private static volatile StreamStopCDNResp[] _emptyArray;
        public int code;
        public String message;

        public StreamStopCDNResp() {
            clear();
        }

        public static StreamStopCDNResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new StreamStopCDNResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static StreamStopCDNResp parseFrom(a r1) throws IOException {
            return new StreamStopCDNResp().mergeFrom(r1);
        }

        public static StreamStopCDNResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (StreamStopCDNResp) h.mergeFrom(new StreamStopCDNResp(), r1);
        }

        public StreamStopCDNResp clear() {
            this.code = 0;
            this.message = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public StreamStopCDNResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            super.writeTo(r3);
        }
    }

    public static final class UpdateMediaTypeReq extends h {
        private static volatile UpdateMediaTypeReq[] _emptyArray;
        public int mediaType;
        public long sid;

        public UpdateMediaTypeReq() {
            clear();
        }

        public static UpdateMediaTypeReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new UpdateMediaTypeReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static UpdateMediaTypeReq parseFrom(a r1) throws IOException {
            return new UpdateMediaTypeReq().mergeFrom(r1);
        }

        public static UpdateMediaTypeReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (UpdateMediaTypeReq) h.mergeFrom(new UpdateMediaTypeReq(), r1);
        }

        public UpdateMediaTypeReq clear() {
            this.sid = 0;
            this.mediaType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            int r2 = this.mediaType;
            if (r2 != 0) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public UpdateMediaTypeReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L22;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            int r1 = r3.readInt32();
            if (r1 == 0) goto L20;
            if (r1 == 1) goto L20;
            if (r1 == 2) goto L20;
            if (r1 != 3) goto L2;
        L20:
            this.mediaType = r1;
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L22:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            int r1 = this.mediaType;
            if (r1 == 0) goto L8;
            r6.writeInt32(2, r1);
        L8:
            super.writeTo(r6);
        }
    }

    public static final class UpdateMediaTypeResp extends h {
        private static volatile UpdateMediaTypeResp[] _emptyArray;
        public int code;
        public String message;

        public UpdateMediaTypeResp() {
            clear();
        }

        public static UpdateMediaTypeResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new UpdateMediaTypeResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static UpdateMediaTypeResp parseFrom(a r1) throws IOException {
            return new UpdateMediaTypeResp().mergeFrom(r1);
        }

        public static UpdateMediaTypeResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (UpdateMediaTypeResp) h.mergeFrom(new UpdateMediaTypeResp(), r1);
        }

        public UpdateMediaTypeResp clear() {
            this.code = 0;
            this.message = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public UpdateMediaTypeResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            super.writeTo(r3);
        }
    }
}
