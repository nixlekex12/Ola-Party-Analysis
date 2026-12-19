package com.yy.liveplatform.proto.nano;

import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.a;
import com.google.protobuf.nano.f;
import com.google.protobuf.nano.h;
import com.google.protobuf.nano.k;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public interface LpfHeartbeat {

    public static final class ConfigMediaParam extends h {
        private static volatile ConfigMediaParam[] _emptyArray;
        public int videoBitrate;
        public int videoCodec;
        public int videoFrameRate;
        public int videoHeight;
        public int videoWidth;

        public ConfigMediaParam() {
            clear();
        }

        public static ConfigMediaParam[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ConfigMediaParam[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ConfigMediaParam parseFrom(a r1) throws IOException {
            return new ConfigMediaParam().mergeFrom(r1);
        }

        public static ConfigMediaParam parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ConfigMediaParam) h.mergeFrom(new ConfigMediaParam(), r1);
        }

        public ConfigMediaParam clear() {
            this.videoWidth = 0;
            this.videoHeight = 0;
            this.videoBitrate = 0;
            this.videoFrameRate = 0;
            this.videoCodec = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.videoWidth;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L5:
            int r2 = this.videoHeight;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        L8:
            int r3 = this.videoBitrate;
            if (r3 == 0) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        L11:
            int r4 = this.videoFrameRate;
            if (r4 == 0) goto L14;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(4, r4);
        L14:
            int r5 = this.videoCodec;
            if (r5 != 0) goto L17;
            return r0;
        L17:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(5, r5);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ConfigMediaParam mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L22;
            if (r0 != 8) goto L7;
            this.videoWidth = r3.readInt32();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.videoHeight = r3.readInt32();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.videoBitrate = r3.readInt32();
            goto L2
        L11:
            if (r0 != 32) goto L13;
            this.videoFrameRate = r3.readInt32();
            goto L2
        L13:
            if (r0 != 40) goto L15;
            this.videoCodec = r3.readInt32();
            goto L2
        L15:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L22:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.videoWidth;
            if (r0 == 0) goto L5;
            r3.writeInt32(1, r0);
        L5:
            int r1 = this.videoHeight;
            if (r1 == 0) goto L8;
            r3.writeInt32(2, r1);
        L8:
            int r2 = this.videoBitrate;
            if (r2 == 0) goto L11;
            r3.writeInt32(3, r2);
        L11:
            int r4 = this.videoFrameRate;
            if (r4 == 0) goto L14;
            r3.writeInt32(4, r4);
        L14:
            int r5 = this.videoCodec;
            if (r5 == 0) goto L17;
            r3.writeInt32(5, r5);
        L17:
            super.writeTo(r3);
        }
    }

    public static final class EncodeMediaParam extends h {
        private static volatile EncodeMediaParam[] _emptyArray;
        public int transVideoBitrate;
        public int videoBitrate;
        public int videoHeight;
        public int videoWidth;

        public EncodeMediaParam() {
            clear();
        }

        public static EncodeMediaParam[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new EncodeMediaParam[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static EncodeMediaParam parseFrom(a r1) throws IOException {
            return new EncodeMediaParam().mergeFrom(r1);
        }

        public static EncodeMediaParam parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (EncodeMediaParam) h.mergeFrom(new EncodeMediaParam(), r1);
        }

        public EncodeMediaParam clear() {
            this.videoWidth = 0;
            this.videoHeight = 0;
            this.videoBitrate = 0;
            this.transVideoBitrate = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.videoWidth;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(5, r1);
        L5:
            int r2 = this.videoHeight;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(6, r2);
        L8:
            int r3 = this.videoBitrate;
            if (r3 == 0) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(7, r3);
        L11:
            int r4 = this.transVideoBitrate;
            if (r4 != 0) goto L14;
            return r0;
        L14:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(8, r4);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public EncodeMediaParam mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L19;
            if (r0 != 40) goto L7;
            this.videoWidth = r3.readInt32();
            goto L2
        L7:
            if (r0 != 48) goto L9;
            this.videoHeight = r3.readInt32();
            goto L2
        L9:
            if (r0 != 56) goto L11;
            this.videoBitrate = r3.readInt32();
            goto L2
        L11:
            if (r0 != 64) goto L13;
            this.transVideoBitrate = r3.readInt32();
            goto L2
        L13:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L19:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.videoWidth;
            if (r0 == 0) goto L5;
            r3.writeInt32(5, r0);
        L5:
            int r1 = this.videoHeight;
            if (r1 == 0) goto L8;
            r3.writeInt32(6, r1);
        L8:
            int r2 = this.videoBitrate;
            if (r2 == 0) goto L11;
            r3.writeInt32(7, r2);
        L11:
            int r4 = this.transVideoBitrate;
            if (r4 == 0) goto L14;
            r3.writeInt32(8, r4);
        L14:
            super.writeTo(r3);
        }
    }

    public static final class LivePublishMediaParam extends h {
        private static volatile LivePublishMediaParam[] _emptyArray;
        public ConfigMediaParam configParam;
        public EncodeMediaParam[] encodeParams;
        public int videoCodecType;

        public LivePublishMediaParam() {
            clear();
        }

        public static LivePublishMediaParam[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LivePublishMediaParam[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LivePublishMediaParam parseFrom(a r1) throws IOException {
            return new LivePublishMediaParam().mergeFrom(r1);
        }

        public static LivePublishMediaParam parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LivePublishMediaParam) h.mergeFrom(new LivePublishMediaParam(), r1);
        }

        public LivePublishMediaParam clear() {
            this.configParam = null;
            this.encodeParams = EncodeMediaParam.emptyArray();
            this.videoCodecType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            ConfigMediaParam r1 = this.configParam;
            if (r1 == null) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(1, r1);
        L5:
            EncodeMediaParam[] r2 = this.encodeParams;
            if (r2 != null) goto L8;
        L16:
            int r3 = this.videoCodecType;
            if (r3 != 0) goto L19;
            return r0;
        L19:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        L8:
            if (r2.length <= 0) goto L16;
            int r4 = 0;
        L10:
            EncodeMediaParam[] r5 = this.encodeParams;
            if (r4 >= r5.length) goto L16;
            EncodeMediaParam r6 = r5[r4];
            if (r6 == null) goto L15;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(2, r6);
        L15:
            r4 = r4 + 1;
            goto L10
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LivePublishMediaParam mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L29;
            if (r0 != 10) goto L7;
            if (this.configParam != null) goto L28;
            this.configParam = new ConfigMediaParam();
        L28:
            r6.readMessage(this.configParam);
            goto L2
        L7:
            if (r0 != 18) goto L9;
            int r1 = k.getRepeatedFieldArrayLength(r6, 18);
            EncodeMediaParam[] r2 = this.encodeParams;
            if (r2 != null) goto L17;
            int r3 = 0;
        L18:
            int r4 = r1 + r3;
            EncodeMediaParam[] r5 = new EncodeMediaParam[r4];
            if (r3 == 0) goto L22;
            System.arraycopy(r2, 0, r5, 0, r3);
        L22:
            if (r3 >= (r4 - 1)) goto L24;
            EncodeMediaParam r7 = new EncodeMediaParam();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L22
        L24:
            EncodeMediaParam r8 = new EncodeMediaParam();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.encodeParams = r5;
            goto L2
        L17:
            r3 = r2.length;
            goto L18
        L9:
            if (r0 != 24) goto L11;
            this.videoCodecType = r6.readInt32();
            goto L2
        L11:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L29:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            ConfigMediaParam r0 = this.configParam;
            if (r0 == null) goto L5;
            r4.writeMessage(1, r0);
        L5:
            EncodeMediaParam[] r1 = this.encodeParams;
            if (r1 != null) goto L8;
        L16:
            int r2 = this.videoCodecType;
            if (r2 == 0) goto L19;
            r4.writeInt32(3, r2);
        L19:
            super.writeTo(r4);
            return;
        L8:
            if (r1.length <= 0) goto L16;
            int r3 = 0;
        L10:
            EncodeMediaParam[] r5 = this.encodeParams;
            if (r3 >= r5.length) goto L16;
            EncodeMediaParam r6 = r5[r3];
            if (r6 == null) goto L15;
            r4.writeMessage(2, r6);
        L15:
            r3 = r3 + 1;
            goto L10
        }
    }

    public static final class LivePublishQualityResult extends h {
        private static volatile LivePublishQualityResult[] _emptyArray;
        public int catonLevel;
        public long liveUid;

        public LivePublishQualityResult() {
            clear();
        }

        public static LivePublishQualityResult[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LivePublishQualityResult[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LivePublishQualityResult parseFrom(a r1) throws IOException {
            return new LivePublishQualityResult().mergeFrom(r1);
        }

        public static LivePublishQualityResult parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LivePublishQualityResult) h.mergeFrom(new LivePublishQualityResult(), r1);
        }

        public LivePublishQualityResult clear() {
            this.liveUid = 0;
            this.catonLevel = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.liveUid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            int r2 = this.catonLevel;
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
        public LivePublishQualityResult mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L26;
            if (r0 != 8) goto L7;
            this.liveUid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            int r1 = r3.readInt32();
            if (r1 == 0) goto L24;
            if (r1 == 1) goto L24;
            if (r1 == 2) goto L24;
            if (r1 == 3) goto L24;
            if (r1 == 4) goto L24;
            if (r1 != 5) goto L2;
        L24:
            this.catonLevel = r1;
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L26:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.liveUid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            int r1 = this.catonLevel;
            if (r1 == 0) goto L8;
            r6.writeInt32(2, r1);
        L8:
            super.writeTo(r6);
        }
    }

    public static final class LivePublishQualityResultCast extends h {
        private static volatile LivePublishQualityResultCast[] _emptyArray;
        public LivePublishQualityResult qualityResult;
        public String streamRoomId;

        public LivePublishQualityResultCast() {
            clear();
        }

        public static LivePublishQualityResultCast[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LivePublishQualityResultCast[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LivePublishQualityResultCast parseFrom(a r1) throws IOException {
            return new LivePublishQualityResultCast().mergeFrom(r1);
        }

        public static LivePublishQualityResultCast parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LivePublishQualityResultCast) h.mergeFrom(new LivePublishQualityResultCast(), r1);
        }

        public LivePublishQualityResultCast clear() {
            this.streamRoomId = "";
            this.qualityResult = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            if (this.streamRoomId.equals("") == true) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(1, this.streamRoomId);
        L5:
            LivePublishQualityResult r1 = this.qualityResult;
            if (r1 != null) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeMessageSize(2, r1);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LivePublishQualityResultCast mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 10) goto L7;
            this.streamRoomId = r3.readString();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            if (this.qualityResult != null) goto L14;
            this.qualityResult = new LivePublishQualityResult();
        L14:
            r3.readMessage(this.qualityResult);
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            if (this.streamRoomId.equals("") == true) goto L5;
            r3.writeString(1, this.streamRoomId);
        L5:
            LivePublishQualityResult r0 = this.qualityResult;
            if (r0 == null) goto L8;
            r3.writeMessage(2, r0);
        L8:
            super.writeTo(r3);
        }
    }

    public static final class LpfHeartbeatReq extends h {
        private static volatile LpfHeartbeatReq[] _emptyArray;
        public int backgroundFlag;
        public int heartbeatType;
        public long sid;
        public long uid;

        public LpfHeartbeatReq() {
            clear();
        }

        public static LpfHeartbeatReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LpfHeartbeatReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LpfHeartbeatReq parseFrom(a r1) throws IOException {
            return new LpfHeartbeatReq().mergeFrom(r1);
        }

        public static LpfHeartbeatReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LpfHeartbeatReq) h.mergeFrom(new LpfHeartbeatReq(), r1);
        }

        public LpfHeartbeatReq clear() {
            this.uid = 0;
            this.sid = 0;
            this.heartbeatType = 0;
            this.backgroundFlag = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.uid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            long r2 = this.sid;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(2, r2);
        L8:
            int r3 = this.heartbeatType;
            if (r3 == 0) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        L11:
            int r4 = this.backgroundFlag;
            if (r4 != 0) goto L14;
            return r0;
        L14:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(4, r4);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LpfHeartbeatReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L19;
            if (r0 != 8) goto L7;
            this.uid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.sid = r3.readInt64();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.heartbeatType = r3.readInt32();
            goto L2
        L11:
            if (r0 != 32) goto L13;
            this.backgroundFlag = r3.readInt32();
            goto L2
        L13:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L19:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.uid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            long r1 = this.sid;
            if (r1 == 0) goto L8;
            r6.writeInt64(2, r1);
        L8:
            int r2 = this.heartbeatType;
            if (r2 == 0) goto L11;
            r6.writeInt32(3, r2);
        L11:
            int r3 = this.backgroundFlag;
            if (r3 == 0) goto L14;
            r6.writeInt32(4, r3);
        L14:
            super.writeTo(r6);
        }
    }

    public static final class LpfHeartbeatResp extends h {
        private static volatile LpfHeartbeatResp[] _emptyArray;
        public int code;
        public String message;

        public LpfHeartbeatResp() {
            clear();
        }

        public static LpfHeartbeatResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LpfHeartbeatResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LpfHeartbeatResp parseFrom(a r1) throws IOException {
            return new LpfHeartbeatResp().mergeFrom(r1);
        }

        public static LpfHeartbeatResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LpfHeartbeatResp) h.mergeFrom(new LpfHeartbeatResp(), r1);
        }

        public LpfHeartbeatResp clear() {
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
        public LpfHeartbeatResp mergeFrom(a r3) throws IOException {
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

    public static final class ReportLivePublishMediaParamReq extends h {
        private static volatile ReportLivePublishMediaParamReq[] _emptyArray;
        public LivePublishMediaParam param;
        public String streamRoomId;

        public ReportLivePublishMediaParamReq() {
            clear();
        }

        public static ReportLivePublishMediaParamReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ReportLivePublishMediaParamReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ReportLivePublishMediaParamReq parseFrom(a r1) throws IOException {
            return new ReportLivePublishMediaParamReq().mergeFrom(r1);
        }

        public static ReportLivePublishMediaParamReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ReportLivePublishMediaParamReq) h.mergeFrom(new ReportLivePublishMediaParamReq(), r1);
        }

        public ReportLivePublishMediaParamReq clear() {
            this.streamRoomId = "";
            this.param = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            if (this.streamRoomId.equals("") == true) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(1, this.streamRoomId);
        L5:
            LivePublishMediaParam r1 = this.param;
            if (r1 != null) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeMessageSize(2, r1);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ReportLivePublishMediaParamReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 10) goto L7;
            this.streamRoomId = r3.readString();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            if (this.param != null) goto L14;
            this.param = new LivePublishMediaParam();
        L14:
            r3.readMessage(this.param);
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            if (this.streamRoomId.equals("") == true) goto L5;
            r3.writeString(1, this.streamRoomId);
        L5:
            LivePublishMediaParam r0 = this.param;
            if (r0 == null) goto L8;
            r3.writeMessage(2, r0);
        L8:
            super.writeTo(r3);
        }
    }

    public static final class ReportLivePublishMediaParamResp extends h {
        private static volatile ReportLivePublishMediaParamResp[] _emptyArray;
        public int code;
        public String message;
        public LivePublishQualityResult qualityResult;

        public ReportLivePublishMediaParamResp() {
            clear();
        }

        public static ReportLivePublishMediaParamResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ReportLivePublishMediaParamResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ReportLivePublishMediaParamResp parseFrom(a r1) throws IOException {
            return new ReportLivePublishMediaParamResp().mergeFrom(r1);
        }

        public static ReportLivePublishMediaParamResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ReportLivePublishMediaParamResp) h.mergeFrom(new ReportLivePublishMediaParamResp(), r1);
        }

        public ReportLivePublishMediaParamResp clear() {
            this.code = 0;
            this.message = "";
            this.qualityResult = null;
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
            LivePublishQualityResult r2 = this.qualityResult;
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
        public ReportLivePublishMediaParamResp mergeFrom(a r3) throws IOException {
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
            if (this.qualityResult != null) goto L16;
            this.qualityResult = new LivePublishQualityResult();
        L16:
            r3.readMessage(this.qualityResult);
            goto L2
        L11:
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
            LivePublishQualityResult r1 = this.qualityResult;
            if (r1 == null) goto L11;
            r3.writeMessage(3, r1);
        L11:
            super.writeTo(r3);
        }
    }
}
