import request from '@/utils/request'

// 排班
export function addSchedule(data) {
  return request({
    url: '/schedule/schedule/add',
    method: 'post',
    data: data
  })
}

// 排班列表
export function listSchedule() {
  return request({
    url: '/schedule/schedule/list',
    method: 'get'
  })
}