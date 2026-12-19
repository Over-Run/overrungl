// This file is auto-generated. DO NOT EDIT!
package overrungl.openal;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("al")
@NullMarked
public interface AL {
    int AL_NONE = 0;
    int AL_FALSE = 0;
    int AL_TRUE = 1;
    int AL_SOURCE_RELATIVE = 0x202;
    int AL_CONE_INNER_ANGLE = 0x1001;
    int AL_CONE_OUTER_ANGLE = 0x1002;
    int AL_PITCH = 0x1003;
    int AL_POSITION = 0x1004;
    int AL_DIRECTION = 0x1005;
    int AL_VELOCITY = 0x1006;
    int AL_LOOPING = 0x1007;
    int AL_BUFFER = 0x1009;
    int AL_GAIN = 0x100A;
    int AL_MIN_GAIN = 0x100D;
    int AL_MAX_GAIN = 0x100E;
    int AL_ORIENTATION = 0x100F;
    int AL_SOURCE_STATE = 0x1010;
    int AL_INITIAL = 0x1011;
    int AL_PLAYING = 0x1012;
    int AL_PAUSED = 0x1013;
    int AL_STOPPED = 0x1014;
    int AL_BUFFERS_QUEUED = 0x1015;
    int AL_BUFFERS_PROCESSED = 0x1016;
    int AL_REFERENCE_DISTANCE = 0x1020;
    int AL_ROLLOFF_FACTOR = 0x1021;
    int AL_CONE_OUTER_GAIN = 0x1022;
    int AL_MAX_DISTANCE = 0x1023;
    int AL_SEC_OFFSET = 0x1024;
    int AL_SAMPLE_OFFSET = 0x1025;
    int AL_BYTE_OFFSET = 0x1026;
    int AL_SOURCE_TYPE = 0x1027;
    int AL_STATIC = 0x1028;
    int AL_STREAMING = 0x1029;
    int AL_UNDETERMINED = 0x1030;
    int AL_FORMAT_MONO8 = 0x1100;
    int AL_FORMAT_MONO16 = 0x1101;
    int AL_FORMAT_STEREO8 = 0x1102;
    int AL_FORMAT_STEREO16 = 0x1103;
    int AL_FREQUENCY = 0x2001;
    int AL_BITS = 0x2002;
    int AL_CHANNELS = 0x2003;
    int AL_SIZE = 0x2004;
    int AL_UNUSED = 0x2010;
    int AL_PENDING = 0x2011;
    int AL_PROCESSED = 0x2012;
    int AL_NO_ERROR = 0;
    int AL_INVALID_NAME = 0xA001;
    int AL_INVALID_ENUM = 0xA002;
    int AL_INVALID_VALUE = 0xA003;
    int AL_INVALID_OPERATION = 0xA004;
    int AL_OUT_OF_MEMORY = 0xA005;
    int AL_VENDOR = 0xB001;
    int AL_VERSION = 0xB002;
    int AL_RENDERER = 0xB003;
    int AL_EXTENSIONS = 0xB004;
    int AL_DOPPLER_FACTOR = 0xC000;
    int AL_DOPPLER_VELOCITY = 0xC001;
    int AL_SPEED_OF_SOUND = 0xC003;
    int AL_DISTANCE_MODEL = 0xD000;
    int AL_INVERSE_DISTANCE = 0xD001;
    int AL_INVERSE_DISTANCE_CLAMPED = 0xD002;
    int AL_LINEAR_DISTANCE = 0xD003;
    int AL_LINEAR_DISTANCE_CLAMPED = 0xD004;
    int AL_EXPONENT_DISTANCE = 0xD005;
    int AL_EXPONENT_DISTANCE_CLAMPED = 0xD006;

    @FFMDefinition("void alEnable(ALenum capability)")
    void Enable(int capability);

    @FFMDefinition("void alDisable(ALenum capability)")
    void Disable(int capability);

    @FFMDefinition("ALboolean alIsEnabled(ALenum capability)")
    boolean IsEnabled(int capability);

    @FFMDefinition("void alDopplerFactor(ALfloat value)")
    void DopplerFactor(float value);

    @FFMDefinition("void alDopplerVelocity(ALfloat value)")
    void DopplerVelocity(float value);

    @FFMDefinition("void alSpeedOfSound(ALfloat value)")
    void SpeedOfSound(float value);

    @FFMDefinition("void alDistanceModel(ALenum distanceModel)")
    void DistanceModel(int distanceModel);

    @FFMDefinition("const ALchar* alGetString(ALenum param)")
    MemorySegment GetString(int param);

    @FFMDefinition("void alGetBooleanv(ALenum param, ALboolean* values)")
    void GetBooleanv(int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetIntegerv(ALenum param, ALint* values)")
    void GetIntegerv(int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetFloatv(ALenum param, ALfloat* values)")
    void GetFloatv(int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetDoublev(ALenum param, ALdouble* values)")
    void GetDoublev(int param, @FFMNullable MemorySegment values);

    @FFMDefinition("ALboolean alGetBoolean(ALenum param)")
    boolean GetBoolean(int param);

    @FFMDefinition("ALint alGetInteger(ALenum param)")
    int GetInteger(int param);

    @FFMDefinition("ALfloat alGetFloat(ALenum param)")
    float GetFloat(int param);

    @FFMDefinition("ALdouble alGetDouble(ALenum param)")
    double GetDouble(int param);

    @FFMDefinition("ALenum alGetError()")
    int GetError();

    @FFMDefinition("ALboolean alIsExtensionPresent(const ALchar* extname)")
    boolean IsExtensionPresent(@FFMNullable MemorySegment extname);

    @FFMDefinition("void* alGetProcAddress(const ALchar* fname)")
    MemorySegment GetProcAddress(@FFMNullable MemorySegment fname);

    @FFMDefinition("ALenum alGetEnumValue(const ALchar* ename)")
    int GetEnumValue(@FFMNullable MemorySegment ename);

    @FFMDefinition("void alListenerf(ALenum param, ALfloat value)")
    void Listenerf(int param, float value);

    @FFMDefinition("void alListener3f(ALenum param, ALfloat value1, ALfloat value2, ALfloat value3)")
    void Listener3f(int param, float value1, float value2, float value3);

    @FFMDefinition("void alListenerfv(ALenum param, const ALfloat* values)")
    void Listenerfv(int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alListeneri(ALenum param, ALint value)")
    void Listeneri(int param, int value);

    @FFMDefinition("void alListener3i(ALenum param, ALint value1, ALint value2, ALint value3)")
    void Listener3i(int param, int value1, int value2, int value3);

    @FFMDefinition("void alListeneriv(ALenum param, const ALint* values)")
    void Listeneriv(int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetListenerf(ALenum param, ALfloat* value)")
    void GetListenerf(int param, @FFMNullable MemorySegment value);

    @FFMDefinition("void alGetListener3f(ALenum param, ALfloat* value1, ALfloat* value2, ALfloat* value3)")
    void GetListener3f(int param, @FFMNullable MemorySegment value1, @FFMNullable MemorySegment value2, @FFMNullable MemorySegment value3);

    @FFMDefinition("void alGetListenerfv(ALenum param, ALfloat* values)")
    void GetListenerfv(int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetListeneri(ALenum param, ALint* value)")
    void GetListeneri(int param, @FFMNullable MemorySegment value);

    @FFMDefinition("void alGetListener3i(ALenum param, ALint* value1, ALint* value2, ALint* value3)")
    void GetListener3i(int param, @FFMNullable MemorySegment value1, @FFMNullable MemorySegment value2, @FFMNullable MemorySegment value3);

    @FFMDefinition("void alGetListeneriv(ALenum param, ALint* values)")
    void GetListeneriv(int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGenSources(ALsizei n, ALuint* sources)")
    void GenSources(int n, @FFMNullable MemorySegment sources);

    @FFMDefinition("void alDeleteSources(ALsizei n, const ALuint* sources)")
    void DeleteSources(int n, @FFMNullable MemorySegment sources);

    @FFMDefinition("ALboolean alIsSource(ALuint source)")
    boolean IsSource(int source);

    @FFMDefinition("void alSourcef(ALuint source, ALenum param, ALfloat value)")
    void Sourcef(int source, int param, float value);

    @FFMDefinition("void alSource3f(ALuint source, ALenum param, ALfloat value1, ALfloat value2, ALfloat value3)")
    void Source3f(int source, int param, float value1, float value2, float value3);

    @FFMDefinition("void alSourcefv(ALuint source, ALenum param, const ALfloat* values)")
    void Sourcefv(int source, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alSourcei(ALuint source, ALenum param, ALint value)")
    void Sourcei(int source, int param, int value);

    @FFMDefinition("void alSource3i(ALuint source, ALenum param, ALint value1, ALint value2, ALint value3)")
    void Source3i(int source, int param, int value1, int value2, int value3);

    @FFMDefinition("void alSourceiv(ALuint source, ALenum param, const ALint* values)")
    void Sourceiv(int source, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetSourcef(ALuint source, ALenum param, ALfloat* value)")
    void GetSourcef(int source, int param, @FFMNullable MemorySegment value);

    @FFMDefinition("void alGetSource3f(ALuint source, ALenum param, ALfloat* value1, ALfloat* value2, ALfloat* value3)")
    void GetSource3f(int source, int param, @FFMNullable MemorySegment value1, @FFMNullable MemorySegment value2, @FFMNullable MemorySegment value3);

    @FFMDefinition("void alGetSourcefv(ALuint source, ALenum param, ALfloat* values)")
    void GetSourcefv(int source, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetSourcei(ALuint source, ALenum param, ALint* value)")
    void GetSourcei(int source, int param, @FFMNullable MemorySegment value);

    @FFMDefinition("void alGetSource3i(ALuint source, ALenum param, ALint* value1, ALint* value2, ALint* value3)")
    void GetSource3i(int source, int param, @FFMNullable MemorySegment value1, @FFMNullable MemorySegment value2, @FFMNullable MemorySegment value3);

    @FFMDefinition("void alGetSourceiv(ALuint source, ALenum param, ALint* values)")
    void GetSourceiv(int source, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alSourcePlay(ALuint source)")
    void SourcePlay(int source);

    @FFMDefinition("void alSourceStop(ALuint source)")
    void SourceStop(int source);

    @FFMDefinition("void alSourceRewind(ALuint source)")
    void SourceRewind(int source);

    @FFMDefinition("void alSourcePause(ALuint source)")
    void SourcePause(int source);

    @FFMDefinition("void alSourcePlayv(ALsizei n, const ALuint* sources)")
    void SourcePlayv(int n, @FFMNullable MemorySegment sources);

    @FFMDefinition("void alSourceStopv(ALsizei n, const ALuint* sources)")
    void SourceStopv(int n, @FFMNullable MemorySegment sources);

    @FFMDefinition("void alSourceRewindv(ALsizei n, const ALuint* sources)")
    void SourceRewindv(int n, @FFMNullable MemorySegment sources);

    @FFMDefinition("void alSourcePausev(ALsizei n, const ALuint* sources)")
    void SourcePausev(int n, @FFMNullable MemorySegment sources);

    @FFMDefinition("void alSourceQueueBuffers(ALuint source, ALsizei nb, const ALuint* buffers)")
    void SourceQueueBuffers(int source, int nb, @FFMNullable MemorySegment buffers);

    @FFMDefinition("void alSourceUnqueueBuffers(ALuint source, ALsizei nb, ALuint* buffers)")
    void SourceUnqueueBuffers(int source, int nb, @FFMNullable MemorySegment buffers);

    @FFMDefinition("void alGenBuffers(ALsizei n, ALuint* buffers)")
    void GenBuffers(int n, @FFMNullable MemorySegment buffers);

    @FFMDefinition("void alDeleteBuffers(ALsizei n, const ALuint* buffers)")
    void DeleteBuffers(int n, @FFMNullable MemorySegment buffers);

    @FFMDefinition("ALboolean alIsBuffer(ALuint buffer)")
    boolean IsBuffer(int buffer);

    @FFMDefinition("void alBufferData(ALuint buffer, ALenum format, const ALvoid* data, ALsizei size, ALsizei samplerate)")
    void BufferData(int buffer, int format, @FFMNullable MemorySegment data, int size, int samplerate);

    @FFMDefinition("void alBufferf(ALuint buffer, ALenum param, ALfloat value)")
    void Bufferf(int buffer, int param, float value);

    @FFMDefinition("void alBuffer3f(ALuint buffer, ALenum param, ALfloat value1, ALfloat value2, ALfloat value3)")
    void Buffer3f(int buffer, int param, float value1, float value2, float value3);

    @FFMDefinition("void alBufferfv(ALuint buffer, ALenum param, const ALfloat* values)")
    void Bufferfv(int buffer, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alBufferi(ALuint buffer, ALenum param, ALint value)")
    void Bufferi(int buffer, int param, int value);

    @FFMDefinition("void alBuffer3i(ALuint buffer, ALenum param, ALint value1, ALint value2, ALint value3)")
    void Buffer3i(int buffer, int param, int value1, int value2, int value3);

    @FFMDefinition("void alBufferiv(ALuint buffer, ALenum param, const ALint* values)")
    void Bufferiv(int buffer, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetBufferf(ALuint buffer, ALenum param, ALfloat* value)")
    void GetBufferf(int buffer, int param, @FFMNullable MemorySegment value);

    @FFMDefinition("void alGetBuffer3f(ALuint buffer, ALenum param, ALfloat* value1, ALfloat* value2, ALfloat* value3)")
    void GetBuffer3f(int buffer, int param, @FFMNullable MemorySegment value1, @FFMNullable MemorySegment value2, @FFMNullable MemorySegment value3);

    @FFMDefinition("void alGetBufferfv(ALuint buffer, ALenum param, ALfloat* values)")
    void GetBufferfv(int buffer, int param, @FFMNullable MemorySegment values);

    @FFMDefinition("void alGetBufferi(ALuint buffer, ALenum param, ALint* value)")
    void GetBufferi(int buffer, int param, @FFMNullable MemorySegment value);

    @FFMDefinition("void alGetBuffer3i(ALuint buffer, ALenum param, ALint* value1, ALint* value2, ALint* value3)")
    void GetBuffer3i(int buffer, int param, @FFMNullable MemorySegment value1, @FFMNullable MemorySegment value2, @FFMNullable MemorySegment value3);

    @FFMDefinition("void alGetBufferiv(ALuint buffer, ALenum param, ALint* values)")
    void GetBufferiv(int buffer, int param, @FFMNullable MemorySegment values);


    static AL create(SymbolLookup lookup) {
        OpenALLibrary.init();
        var cfg = ffmConfigBuilder(MethodHandles.lookup()).withSymbolLookup(lookup).build();
        return ffmGenerate(AL.class, cfg);
    }

    static AL load() {
        return create(OpenALLibrary.lookup());
    }

    default int GenSources() {
        try (var stack = org.lwjgl.system.SegmentStack.stackPush()) {
            var p = stack.allocate(ValueLayout.JAVA_INT);
            GenSources(1, p);
            return p.get(ValueLayout.JAVA_INT, 0);
        }
    }
    
    default void DeleteSources(int source) {
        try (var stack = org.lwjgl.system.SegmentStack.stackPush()) {
            DeleteSources(1, stack.allocateFrom(ValueLayout.JAVA_INT, source));
        }
    }
    
    default int GenBuffers() {
        try (var stack = org.lwjgl.system.SegmentStack.stackPush()) {
            var p = stack.allocate(ValueLayout.JAVA_INT);
            GenBuffers(1, p);
            return p.get(ValueLayout.JAVA_INT, 0);
        }
    }
    
    default void DeleteBuffers(int buffer) {
        try (var stack = org.lwjgl.system.SegmentStack.stackPush()) {
            DeleteBuffers(1, stack.allocateFrom(ValueLayout.JAVA_INT, buffer));
        }
    }
}
