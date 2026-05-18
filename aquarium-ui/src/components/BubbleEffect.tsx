import React, { useMemo } from 'react';

const BubbleEffect: React.FC = () => {
  // Sinh ngẫu nhiên số lượng và vị trí bóng
  const bubbles = useMemo(() => {
    return Array.from({ length: 30 }).map((_, i) => ({
      id: i,
      size: Math.random() * 20 + 5, // 5px -> 25px
      left: Math.random() * 100, // 0% -> 100%
      animationDuration: Math.random() * 10 + 5, // 5s -> 15s
      animationDelay: Math.random() * 10, // 0s -> 10s
    }));
  }, []);

  return (
    <div style={{ position: 'absolute', top: 0, left: 0, width: '100%', height: '100%', pointerEvents: 'none', zIndex: 5 }}>
      {bubbles.map(b => (
        <div
          key={b.id}
          className="bubble"
          style={{
            width: b.size,
            height: b.size,
            left: `${b.left}%`,
            animationDuration: `${b.animationDuration}s`,
            animationDelay: `${b.animationDelay}s`
          }}
        />
      ))}
    </div>
  );
};

export default BubbleEffect;
