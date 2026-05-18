import React, { useEffect, useState } from 'react';
import { motion, AnimatePresence } from 'framer-motion';

export interface FishProps {
  id: string;
  color: string;
  tier: number;
  foods?: { id: number, x: number, y: number }[];
  onEat?: (id: number) => void;
  onCollectGold?: (id: string) => void;
}

const getRandomPosition = () => {
  const minY = window.innerHeight * 0.35; // Dưới mặt nước 28vh một đoạn
  const maxY = window.innerHeight - 150;
  return {
    x: Math.random() * (window.innerWidth - 200) + 100,
    y: Math.random() * (maxY - minY) + minY,
  };
};

const Fish: React.FC<FishProps> = ({ id, color, tier, foods, onEat, onCollectGold }) => {
  const [target, setTarget] = useState(getRandomPosition());
  const [direction, setDirection] = useState(1);
  const [expPopup, setExpPopup] = useState(false);
  const [hasGold, setHasGold] = useState(false);

  useEffect(() => {
    const goldInterval = setInterval(() => {
      if (Math.random() > 0.6) setHasGold(true);
    }, 10000);
    return () => clearInterval(goldInterval);
  }, []);

  const collectGold = (e: React.MouseEvent) => {
    e.stopPropagation();
    setHasGold(false);
    if (onCollectGold) onCollectGold(id);
  };

  useEffect(() => {
    if (foods && foods.length > 0 && onEat) {
      // Có thức ăn! Tìm hạt đầu tiên
      const food = foods[0];
      setTarget({ x: food.x, y: food.y });
      setDirection(food.x > target.x ? 1 : -1);

      // Mô phỏng thời gian bơi đến ăn
      const eatTimeout = setTimeout(() => {
        onEat(food.id);
        setExpPopup(true);
        setTimeout(() => setExpPopup(false), 1500);
        setTarget(getRandomPosition()); // Đổi hướng ngẫu nhiên
      }, 1500); // 1.5 giây để lao tới ăn
      
      return () => clearTimeout(eatTimeout);
    } else {
      // Không có thức ăn -> Bơi lơ lửng ngẫu nhiên
      const moveInterval = setInterval(() => {
        const newPos = getRandomPosition();
        setDirection(newPos.x > target.x ? 1 : -1);
        setTarget(newPos);
      }, Math.random() * 4000 + 3000);
      return () => clearInterval(moveInterval);
    }
  }, [foods]);

  const scale = 0.8 + (tier * 0.2); // To hơn một chút ở style Chibi

  return (
    <motion.div
      className="fish-entity"
      initial={{ x: target.x, y: target.y }}
      animate={{ x: target.x, y: target.y }}
      transition={{ duration: foods && foods.length > 0 ? 1.5 : 5, ease: "easeInOut" }} // Bơi nhanh khi có mồi
      style={{
        scaleX: direction * scale,
        scaleY: scale,
        filter: "drop-shadow(0px 8px 12px rgba(0, 100, 150, 0.3))"
      }}
    >
      <AnimatePresence>
        {expPopup && (
          <motion.div
            initial={{ opacity: 0, y: -20, scale: 0.5 }}
            animate={{ opacity: 1, y: -50, scale: 1 }}
            exit={{ opacity: 0, y: -70 }}
            style={{ position: 'absolute', top: 0, left: 20, color: '#FF4081', fontWeight: 900, fontSize: 24, zIndex: 20, transform: `scaleX(${direction > 0 ? 1 : -1})` }}
          >
            +10 EXP
          </motion.div>
        )}
      </AnimatePresence>

      {hasGold && (
        <motion.div
          className="fish-gold-bubble"
          onClick={collectGold}
          initial={{ y: 0, scale: 0.5 }}
          animate={{ y: -target.y + window.innerHeight * 0.28, scale: 1 }}
          transition={{ duration: 4, ease: "easeOut" }}
          style={{ 
            position: 'absolute', 
            top: 0, left: 30, 
            fontSize: 32, 
            cursor: 'pointer', 
            zIndex: 30, 
            filter: 'drop-shadow(0 4px 6px rgba(255, 215, 0, 0.5))',
            pointerEvents: 'auto'
          }}
        >
          <img 
            src="/gold-bubble.png" 
            alt="Gold Bubble" 
            style={{ width: '60px', height: '60px' }} 
          />
        </motion.div>
      )}

      {/* Chibi SVG Fish */}
      <svg width="100" height="90" viewBox="0 0 100 90" fill="none" xmlns="http://www.w3.org/2000/svg">
        {/* Cute Tail */}
        <motion.path 
          d="M 25 45 Q 0 20 5 45 Q 0 70 25 45 Z" 
          fill={color} 
          animate={{ d: ["M 25 45 Q 0 20 5 45 Q 0 70 25 45 Z", "M 25 45 Q 10 30 15 45 Q 10 60 25 45 Z", "M 25 45 Q 0 20 5 45 Q 0 70 25 45 Z"] }}
          transition={{ repeat: Infinity, duration: foods && foods.length > 0 ? 0.2 : 0.8 }} // Đuôi vẫy nhanh khi ăn
        />
        
        {/* Round Chibi Body */}
        <ellipse cx="60" cy="45" rx="35" ry="30" fill={color} />
        
        {/* Belly Gradient (Lighter color) */}
        <ellipse cx="60" cy="55" rx="25" ry="15" fill="rgba(255,255,255,0.4)" />

        {/* Top Fin */}
        <path d="M 45 15 Q 60 -5 70 18 Z" fill={color} style={{ opacity: 0.9 }} />
        
        {/* Bottom Fin */}
        <motion.path 
          d="M 45 75 Q 60 95 65 72 Z" 
          fill={color} 
          style={{ opacity: 0.9 }}
          animate={{ rotate: [0, -10, 0] }}
          transition={{ repeat: Infinity, duration: 1 }}
        />

        {/* Big Cute Eye */}
        <circle cx="75" cy="35" r="12" fill="white" />
        <circle cx="80" cy="35" r="6" fill="#2c3e50" />
        <circle cx="82" cy="32" r="2.5" fill="white" /> {/* Eye highlight */}

        {/* Blush */}
        <ellipse cx="65" cy="45" rx="6" ry="3" fill="#FF8A80" opacity="0.6" />

        {/* Mouth (Smile) */}
        <path d="M 90 48 Q 92 52 87 55" stroke="#2c3e50" strokeWidth="2.5" strokeLinecap="round" fill="transparent" />
      </svg>
    </motion.div>
  );
};

export default Fish;
